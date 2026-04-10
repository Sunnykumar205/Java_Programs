class MyThreads extends Thread{
public void run(){
	System.out.println("Thread is running....");
}
}
public class demo{
	public static void main(String[]args){
	MyThreads t = new MyThreads();
	t.start();
}
}