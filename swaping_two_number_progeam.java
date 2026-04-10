import java.util.Scanner;
public class swaping_two_number_progeam {
    public static void main(String[] args) {
        int a,b,c;
        Scanner scanner = new Scanner(System.in);
        a=scanner.nextInt();
        b=scanner.nextInt();
        c=a;
        a=b;
        b=c;
        System.out.println(a+","+b);
        scanner.close();
    }
}
