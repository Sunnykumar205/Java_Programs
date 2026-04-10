import java.util.*;
import java.io.*;

class Solution{
    public static void main(String []argh){
        int a=0,b=0,n=0,result=a,var=1,t=0;
        Scanner in = new Scanner(System.in);
        t=in.nextInt();
        for(int i=0;i<t;i++){
             a = in.nextInt();
             b = in.nextInt();
             n = in.nextInt();
        
        in.close();
        for(int j=0;j<n;j++){
            result += var*b;  
            System.out.printf(result + " ");
            var *=2;
        }
        System.out.println();
        }
    }
}
// Scanner in = new Scanner(System.in);
//         int t=in.nextInt();
//         for(int i=0;i<t;i++){
//             int a = in.nextInt();
//             int b = in.nextInt();
//             int n = in.nextInt();
        
//         int aux=1;
//         int sum=a;
//         int compteur =0;
//         while(compteur<n){
//             sum+=aux*b;
//             System.out.printf(sum+" ");
//             aux*=2;
//             compteur++;  
//         }
//         System.out.println();
//         } in.close();
        
//     }
// }