public class first_thread_using_extends {
    public static void main(String[]args) throws InterruptedException{
        World world = new World();
        // Thread th = new Thread(world);
        // th.start();
        System.out.println(world.getState());
        world.start();
        System.out.println(world.getState());
        System.out.println(Thread.currentThread().getName());
// System.out.println(Thread.currentThread().getState());
        Thread.sleep(3000);
        world.sleep(2000);
        System.out.println(world.getState());
        System.out.println(Thread.currentThread().getState());
    }
}
class World extends Thread{
    @Override
    public void run(){
        try{
            Thread.sleep(10);
        }catch(InterruptedException e){
            System.out.println("error"+ e.getMessage());
        }
        
        // for(int i=0;i<=10;i++){
        //     System.out.println("thread is running");
        // }
    }
}

