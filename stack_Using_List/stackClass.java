import java.util.Scanner;
import java.util.ArrayList;
public class stackClass{
    static class Stack{
        static ArrayList<Integer> list = new ArrayList<>();
        public static boolean isEmpty(){
            return list.size()==0;
        }
        public static void push(int data){
                list.add(data);
        }
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int size = list.size()-1;
            int top = list.get(size);
            list.remove(size);
            return top;
        }
        public static int peek(){
            if(isEmpty()){
                return -1;
            }
            int top = list.get(list.size()-1);
            return top;
        }
        // public static int getMin(){

        // }
    }
    public static void main(String[] args) {
        Stack s = new Stack();
        Scanner sc = new Scanner(System.in);
        s.push(sc.nextInt());
        s.push(2);
        s.push(3);
        s.push(4);
        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}