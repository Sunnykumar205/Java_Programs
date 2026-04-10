import java.util.Scanner;
public class function_to_print_largest_of_two_numbers{
    public static void main(String[] args) {
        int a,b;
        Scanner scanner = new Scanner(System.in);
        a= scanner.nextInt();
        b=scanner.nextInt();
        function_to_print_largest_of_two_numbers thisIs = new function_to_print_largest_of_two_numbers();
        int c = thisIs.grateNumber(a,b);
        System.out.println(c + " is grater");
    }
    int grateNumber(int a,int b){
    if(a<b){
        return b;
    }else{
        return a;
    }
}
}

