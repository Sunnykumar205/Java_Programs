import java.util.Scanner;
public class circumference_using_function {
    public static void main(String[] args) {
        float radious;
        Scanner sc = new Scanner(System.in);
        radious = sc.nextFloat();
        sc.close();
        circumference_using_function newCir = new circumference_using_function();
        System.out.println("circumference is : " + newCir.circumference(radious));
    }
    public double circumference(float r){
        double result=0;
        result = 2*3.14*r; 
        return result;
    }
}
