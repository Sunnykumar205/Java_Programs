import java.util.Scanner;
class program_to_find_the_average_of_three_number{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a,b,c;
        float sum=0;
        a = scanner.nextInt();
        b = scanner.nextInt();
        c = scanner.nextInt();
        sum = (a+b+c)/3;
        scanner.close();
        System.out.println("the average of three number is: " + sum);
    }
}