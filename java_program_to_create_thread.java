class  MyThreadsss extends Thread {
    public void run(){
        System.out.println(getName() + " is running...");
        try{
            Thread.sleep(5000);
        }catch(InterruptedException e){
            System.out.println(getName() + " was interrupted ");
        }
        System.out.println(getName() + " has finished ");
    }
}
public class java_program_to_create_thread{
    public static void main(String[]args){
        MyThreadsss t1 = new MyThreadsss();
        t1.setName("My First Thread ");
        System.out.println("Thread Name: "+ t1.getName());
        t1.start();
    }
}
