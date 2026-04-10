import java.util.Scanner;
public class sum_of_odd_number_from_1_to_n_using_func {
    public static void main(String[]args){
        int num;
        Scanner sc = new Scanner(System.in);
        System.out.println("Entern the number : ");
        num = sc.nextInt();
        sc.close();
        System.out.println(sum(num));
    }
    public static int sum(int n){
        int result=0;
        for(int i=1;i<=n;i+=2){
            result +=i;
        }
        return result;
    }
}
