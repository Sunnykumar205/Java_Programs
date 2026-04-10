import java.util.Scanner;
public class average_using_func {
    public static void main(String[]args){
        double n1,n2,n3;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers : ");
        n1 = sc.nextInt();
        n2 = sc.nextInt();
        n3 = sc.nextInt();
        sc.close();
        average_using_func av = new average_using_func();
        double finalRes = av.average(n1,n2,n3);
        System.out.println(finalRes);
    }
    public double average(double n1, double n2,double n3){
        double average=0;
        average = (n1 + n2 + n3)/3;
        return average;
    }
}
