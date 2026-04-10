

import java.util.Scanner;
class shispal_sir {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        int currentSum = 0,MaxSum=0,start=0,end=0;
        int[] arr = {-2,-1};
        int sum=0;
        int maxim=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            maxim=Math.max(sum,maxim);
            if(sum<=0){
                sum=0;
            }
        }
        System.out.println(maxim);


        for(int i=0;i<arr.length;i++){
            currentSum=0;
            for(int j=i;j<arr.length;j++){
                currentSum+=arr[j];
                MaxSum = Math.max(currentSum,MaxSum);
                // currentSum+=arr[j];
                // if(currentSum>MaxSum){
                //     MaxSum=currentSum;
                //     start = i;
                //     end=j;
                // }
                // for(int k=i;k<=j;k++){
                //     currentSum+=arr[k];
                //     // System.out.print(arr[k]+" ");
                // }
                // MaxSum=Math.max(MaxSum, currentSum);
            }
        }
        // int sum=0;
        // for(int i=start;i<=end;i++){
        //     sum += arr[i];
        // }
        System.out.println(MaxSum);

    }
}
