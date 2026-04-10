import java.util.Scanner;
public class circumference_using_function {
    public static void main(String[]args){
        System.out.println("Circumference of Circle : "+ circumference());
    }
    public static double circumference(){
        double radious,result=0;
        Scanner sc = new Scanner(System.in);
        radious = sc.nextInt();
        sc.close();
        result = 2*3.14*radious;
        return result;
    }
}
