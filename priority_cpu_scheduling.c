#include <stdio.h>
struct Process {
    int pid;          // Process ID
    int burst_time;   // Burst time
    int priority;     // Priority
    int wait_time;    // Waiting time
    int turnaround_time; // Turnaround time
};
int main() {
    int n;
    printf("Enter the number of processes: ");
    scanf("%d", &n);
    struct Process p[n];
    printf("Enter burst time and priority for each process:\n");
    for (int i = 0; i < n; i++) {
        p[i].pid = i + 1;
        printf("Process %d (Burst Time Priority): ", i + 1);
        scanf("%d %d", &p[i].burst_time, &p[i].priority);
    }
    for (int i = 0; i < n - 1; i++) {
        for (int j = i + 1; j < n; j++) {
            if (p[i].priority > p[j].priority) {
                struct Process temp = p[i];
                p[i] = p[j];
                p[j] = temp;
            }
        }
    }
    p[0].wait_time = 0;
    p[0].turnaround_time = p[0].burst_time;

    for (int i = 1; i < n; i++) {
        p[i].wait_time = p[i - 1].wait_time + p[i - 1].burst_time;
        p[i].turnaround_time = p[i].wait_time + p[i].burst_time;
    }
    printf("\nPID\tBurst Time\tPriority\tWaiting Time\tTurnaround Time\n");
    for (int i = 0; i < n; i++) {
        printf("%d\t%d\t\t%d\t\t%d\t\t%d\n",
               p[i].pid, p[i].burst_time, p[i].priority, p[i].wait_time, p[i].turnaround_time);
    }
    float avg_wait_time = 0;
    float avg_turnaround_time = 0;
    for (int i = 0; i < n; i++) {
        avg_wait_time += p[i].wait_time;
        avg_turnaround_time += p[i].turnaround_time;
    }
    printf("\nAverage Waiting Time: %.2f\n", avg_wait_time / n);
    printf("Average Turnaround Time: %.2f\n", avg_turnaround_time / n);
    return 0;
}
