import java.io.IOException;
public class airthmetic_exception {
    public static void main(String[] args){
        int[] numerators = {20,10,30,40};
        int[] denominators = {2,5,0,10};
        for(int i=0; i<denominators.length;i++){
            System.out.println(divide(numerators[i], denominators[i]));
        }
        System.out.println("Good job");
    }
    public static int divide(int a, int b){
        try{
            return a/b;
        }catch(ArithmeticException e){
            System.out.println("Error: " + e.getMessage());
            return -1;
        }
        
    }
}
