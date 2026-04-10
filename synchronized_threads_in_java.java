import java.lang.InterruptedException;
class shared{
    int data;
    boolean hashValue = false;
    synchronized void produce(int value){
        while(hashvalue){
            try {
                wait();
            } catch (InterruptedException e){
                System.out.println("erro "+e.getMessage());
            }
        }
        data=value;
        System.out.println("produced:"+value);
        hashValue = true;
        notify();
    }
}
class producer extends Thread{
    shared obj;
    producer(int obj){
        this.obj=obj;
}
void run(){
    for(int i=1;i<=5;i++){
        obj.produce(i);
    }
}
}
class consumer extends Thread{
    shared obj;
    consumer(int obj){
        this.obj=obj;
}
void run(){
    for(int i=1;i<=5;i++){
        obj.consume(i);
    }
}
}
public class synchronized_threads_in_java {
    public static void main(String[]args){
        shared s = new shared();
        producer p = new producer(s);
        consumer c = new consumer(s);
        p.start();
        c.start();
    }
}
