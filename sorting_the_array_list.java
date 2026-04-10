import java.util.Scanner;
import java.util.ArrayList;
// import java.util.Collection;
// import java.util.Collections;
public class sorting_the_array_list{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        int input;
        System.out.println("enter the array element: ");
        while(scanner.hasNextInt()){
            input = scanner.nextInt();
            arr.add(input);
        }
        int target = scanner.nextInt();

        scanner.nextLine();
        for(int l=0;l<arr.size()-1;l++){
        for(int k=0;k<arr.size()-1;k++){
            int sum=0;
            sum=arr.get(l)+arr.get(k+1);
            if(sum==target){
            }
            }
        }
        // for(int j=0;j<arr.size()-1;j++){
        // for(int i=0;i<arr.size()-1;i++){
        //     if(arr.get(i)>arr.get(i+1)){
        //         int temp = arr.get(i);
        //         arr.set(i, arr.get(i+1));
        //         arr.set(i+1, temp);
        //     }
        // }
        // }
        //Collections.sort(arr);
        System.out.println(arr);
        scanner.close();
    }
}