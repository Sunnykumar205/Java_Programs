import java.util.Scanner;
public class function_to_check_grater_number {
    public static void main(String[]args){
        int num1,num2;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers : ");
        num1 = sc.nextInt();
        num2 = sc.nextInt();
        sc.close();
        System.out.println("Grater Number is : "+ grater(num1,num2));
    }
    public static int grater(int n1,int n2){
        if(n1>n2){
            return n1;
        }else{
            return n2;
        }
    }
}
