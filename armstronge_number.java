import java.util.Scanner;
import java.lang.Math;
public class armstronge_number {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int base,newNum;
        base=scanner.nextInt();
        int exponent=0;
        int basenumber=base;
        int myNewNum=base;
        int finalResult=0;
        
        while(myNewNum!=0){
            myNewNum/=10;
            exponent++;
        }
        double result=0;
        // System.out.println(exponent);
        for(int i=0;i<exponent;i++){
            
            newNum=base%10;
            result+=Math.pow(newNum,exponent);
            finalResult=(int)result;
            base=base/10;
        }
        // System.out.println(result);
        // System.out.println(finalResult);
        // System.out.println(basenumber);

        if(finalResult==basenumber){
            System.out.println(finalResult+" Number is armstrong");
        }else{
            System.out.println(finalResult+" Number is not armstrong");
        }
        scanner.close();

    }
}






// class Animal {
//     void makeSound() {
//         System.out.println("Animal makes a sound");
//     }
// }

// class Dog extends Animal {
    
//     void makeSound() {
//         System.out.println("Dog barks");
//     }
// }

// public class armstronge_number {
//     public static void main(String[] args) {
//         Animal myAnimal = new Dog();
//         myAnimal.makeSound();
//     }
// }



// import java.util.Scanner;
// public class armstronge_number {
//     public static void main(String[] args) {
//         int a;
//         Scanner scanner = new Scanner(System.in);
//         a=scanner.nextInt();
//         for(int i=0;i<a;i++){
//             a=a%10;
            
//         }

//     }
// }
