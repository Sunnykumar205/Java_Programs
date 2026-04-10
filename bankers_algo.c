#include <stdio.h>
#include <stdlib.h>
#include <pthread.h>
#include <semaphore.h>
#include <unistd.h> // For sleep

#define BUFFER_SIZE 5
#define NUM_PRODUCERS 2
#define NUM_CONSUMERS 2
#define MAX_ITEMS 10

int buffer[BUFFER_SIZE];
int in = 0; // Index for producer
int out = 0; // Index for consumer
int produced_count = 0;
int consumed_count = 0;

sem_t empty; // Counts empty slots in the buffer
sem_t full;  // Counts full slots in the buffer
pthread_mutex_t mutex; // Protects access to the buffer and shared counters

void *producer(void *arg) {
    int item;
    while (produced_count < MAX_ITEMS) {
        item = rand() % 100; // Produce a random item

        sem_wait(&empty); // Wait if buffer is full
        pthread_mutex_lock(&mutex); // Acquire lock for buffer access

        if (produced_count < MAX_ITEMS) {
            buffer[in] = item;
            printf("Producer %ld produced item %d at index %d\n", (long)arg, item, in);
            in = (in + 1) % BUFFER_SIZE;
            produced_count++;
        }
        
        pthread_mutex_unlock(&mutex); // Release lock
        sem_post(&full); // Signal that a slot is full

        usleep(rand() % 500000); // Simulate production time
    }
    return NULL;
}

void *consumer(void *arg) {
    int item;
    while (consumed_count < MAX_ITEMS) {
        sem_wait(&full); // Wait if buffer is empty
        pthread_mutex_lock(&mutex); // Acquire lock for buffer access

        if (consumed_count < MAX_ITEMS) {
            item = buffer[out];
            printf("Consumer %ld consumed item %d from index %d\n", (long)arg, item, out);
            out = (out + 1) % BUFFER_SIZE;
            consumed_count++;
        }

        pthread_mutex_unlock(&mutex); // Release lock
        sem_post(&empty); // Signal that a slot is empty

        usleep(rand() % 500000); // Simulate consumption time
    }
    return NULL;
}

int main() {
    pthread_t prod_threads[NUM_PRODUCERS];
    pthread_t cons_threads[NUM_CONSUMERS];

    // Initialize semaphores
    sem_init(&empty, 0, BUFFER_SIZE);
    sem_init(&full, 0, 0);
    pthread_mutex_init(&mutex, NULL);

    // Create producer threads
    for (long i = 0; i < NUM_PRODUCERS; i++) {
        pthread_create(&prod_threads[i], NULL, producer, (void *)(i + 1));
    }

    // Create consumer threads
    for (long i = 0; i < NUM_CONSUMERS; i++) {
        pthread_create(&cons_threads[i], NULL, consumer, (void *)(i + 1));
    }

    // Join producer threads
    for (int i = 0; i < NUM_PRODUCERS; i++) {
        pthread_join(prod_threads[i], NULL);
    }

    // Join consumer threads
    for (int i = 0; i < NUM_CONSUMERS; i++) {
        pthread_join(cons_threads[i], NULL);
    }

    // Destroy semaphores and mutex
    sem_destroy(&empty);
    sem_destroy(&full);
    pthread_mutex_destroy(&mutex);

    return 0;
}