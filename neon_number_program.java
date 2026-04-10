import java.util.Scanner;
public class neon_number_program{
    public static void main(String[]args){
        int num,sum=0;
        Scanner sc = new Scanner(System.in);
        num = sc.nextInt();
        int a = num*num;
        while(a!=0){
            int rem = a%10;
            sum +=rem;
            a/=10;   
    }
    if(sum==num){
            System.out.println("number is neon");
        }else{
            System.out.println("not a neon number");
        }
}
}