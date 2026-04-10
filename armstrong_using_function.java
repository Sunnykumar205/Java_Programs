import java.util.Scanner;
import java.lang.Math;
public class armstrong_using_function{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int Number=input.nextInt();
        input.close();
        if(isArmstrong(Number)){
            System.out.println(Number +" is armstrong");
        }else{
            System.out.println(Number +" is not armstrong");
        }

        
        
    } 
    public static boolean isArmstrong(int num) {
        int originalNumber=num;
        int sum=0;
        int numberOfDigit=String.valueOf(num).length();
while(num!=0){
        int digit =num%10;
        sum+=Math.pow(digit, numberOfDigit);
        num/=10;
    }
    return sum==originalNumber;
}
}
