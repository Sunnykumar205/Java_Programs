import java.util.Scanner;
public class program_to_print_the_sum_of_odd_numbers_from_0_to_N {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a,sum=0;
        a = scanner.nextInt();
        for(int i=1;i<a;i++){
            if(i/2!=0){
                sum+=i;
            }
        }
        System.out.println("sum of odd number is: " + sum);
    }}
