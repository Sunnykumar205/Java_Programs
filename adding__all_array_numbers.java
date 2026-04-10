import java.util.Scanner;
import java.util.ArrayList;

public class adding__all_array_numbers{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size;
        size = scanner.nextInt();
        int[] arr= new int[size];       //new int[5];
        int sum=0;
        ArrayList<Integer> arra = new ArrayList();

        while(scanner.hasNextInt()){
            int inputValue = scanner.nextInt();
            arra.add(inputValue);
        }
        int[] newval = new int[10];
        for(int numbers : arra){
            sum += numbers;
            for(int i=0;i<=10;i++){
                newval[i] = numbers;
            }
            
        }
        for(int n : newval){
            System.out.println(n);
        }
        System.out.println(arra);
        System.out.println(sum);

        // for(int i=0;i<size;i++){
        //     // System.out.println("Enter the array: ");
        //     arr[i]=scanner.nextInt();
        // }
        // for (int i=0;i<size;i++){
            
        //     sum+=arr[i];
        // }
        // System.out.println("sum of array is: "+sum);
        scanner.close();
    }    
}
