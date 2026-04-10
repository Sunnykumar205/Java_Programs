public class queue_using_array{
    static class Queue{
        static int arr[];
        static int size;
        static int rare = -1;
        static int front = -1;
        Queue(int n){
            arr = new int[n];
            this.size=n;
        }
        public static boolean isEmpty(){
            return rare==-1 && front==-1;
        }
        public static boolean isFull(){
            return (rare+1)%size==front;
        }
        public static void add(int data){
            if(isFull()){
                System.out.println("Queue is full");
                return;
            }
            if(front==-1){
                front=0;
            }
            rare=(rare+1)%size;
            arr[rare]=data;
        }
        public static int remove(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            int res = arr[front];
            if(rare==front){
                rare=front=-1;
            }else{
                front = (front+1)%size;
            }
            // rare=(rare+1)%size;
            return res;
        }
        public static int peek(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            return arr[front];
        }
    }
    public static void main(String[]args){
        Queue q = new Queue(5);
        q.add(1);
        q.add(2);
        q.add(3);
        q.remove();
        q.add(4);
        q.add(5);
        q.add(7);
        q.remove();
        q.add(9);
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}