import java.util.Scanner;
public class fibonacci_series_using_func {
    public static void main(String[]args){
        int n,a=0,b=1,prev=0,next=0,newNum=0;
        Scanner sc = new Scanner(System.in);
        n=sc.nextInt();
        for(int i=0;i<n;i++){
            if(next<=1){
                System.out.print(","+next++);
            }else{
                System.out.print(","+next);
                a=b;
                b=next;
                next = a+b;
            }
        }
    }
}
