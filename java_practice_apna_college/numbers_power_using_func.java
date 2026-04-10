import java.util.Scanner;
public class numbers_power_using_func {
    public static void main(String[]args){
        int x,n;
        Scanner sc = new Scanner(System.in);
        x = sc.nextInt();
        n = sc.nextInt();
        sc.close();
        System.out.println("X power n is : "+ power(x, n));
    }
    public static int power(int n1,int n2){
        int result = n1;
        for(int i=1;i<n2;i++){
            result *= n1;
        }
        return result;
    }
}
