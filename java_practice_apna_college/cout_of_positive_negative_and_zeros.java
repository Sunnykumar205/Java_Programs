import java.util.Scanner;
public class cout_of_positive_negative_and_zeros{
    public static void main(String[]args){
        int num,positive=-1,negative=0,zero=0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter numbers and 1212 to stop");
        do{
            num = sc.nextInt();
            if(num>0){
                positive++;
            }else if(num<0){
                negative++;
            }else{
                zero++;
            }
        }while(num!=1212);
        System.out.println("positives are : "+positive + " negatives are : "+ negative + " zeros are : "+zero);
    }
}