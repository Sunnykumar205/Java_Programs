import java.util.Scanner;

public class gratest_common_divisor_using_func {
    public static void main(String[]args){
        int num1,num2;
        Scanner sc = new Scanner(System.in);
        num1 = sc.nextInt();
        num2 = sc.nextInt();
        System.out.println("GCF is : "+gcf(num1, num2));
    }
    public static int gcf(int num1,int num2){
        if(num1>num2){
            for(int i=num1/2;i>0;i--){
                if(num1%i==0 && num2%i==0){
                    return i;
                }
            }
        }else{
            for(int i=num2/2;i>0;i--){
                if(num1%i==0 && num2%i==0){
                    return i;
                }
            }
        }
        return 0;
    }
}
