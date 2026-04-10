import java.util.Scanner;
class Solution {
    // public int twoSum(int[] nums, int target) {
    //     for(int i=0;i<nums.length;i++){

    //     }
    // }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int lenthOfArray = sc.nextInt();
        int[] nums = new int[lenthOfArray];
        for(int i=0;i<lenthOfArray;i++){
            nums[i]=sc.nextInt();
        }
        int target = sc.nextInt();
        sc.close();
        for(int j=0;j<nums.length;j++){
            System.out.print(nums[j]);
        }
    }
}





// // Abstract class
// abstract class Sunstar {
//     abstract void printInfo();
// }

// // Abstraction performed using extends
// class Employee extends Sunstar {
//     void printInfo()
//     {
//         String name = "avinash";
//         int age = 21;
//         float salary = 222.2F;

//         System.out.println(name);
//         System.out.println(age);
//         System.out.println(salary);
//     }
// }

// // Base class
// class Base {
//     public static void main(String args[])
//     {
//         Employee s = new Employee();
//         s.printInfo();
//     }
// }





// class Person{
// 	String name;
// 	Person(){
//        System.out.println("In Person class");
//     }
// }
// class Student extends Person{
// 	Student(){
//        System.out.println("In Student class");
//     }
// 	int id;
// 	public static void main(String[] a){
// 		Student ob=new Student(); //Line 1
// 		ob.name="abc"; //Line 2
// 		ob.id=123;}
// }





// public class Bank{
//     String bankName;
//     String area;
//     String phoneNo;
//     public static void main(String[] args){
//         Bank bank2=new Bank("abc","xyz","pqr");
//         System.out.println(bank2.bankName);
//         System.out.println(bank2.area);

//     }
//     Bank(String bankName,String area,String phoneNo){
//         this.bankName=bankName;
//         this.area=area;
//     }
// }
// class Demo{
// 	int i;
// 	Demo (int i){
// 		System.out.println(i);
// 		this.i = i;
// 	}
// 	public static void main(String[] args){
// 		Demo obj = new Demo(10);
// 		Demo obj1 = new Demo(6);
// 		System.out.println(obj.i);
// 	}
// }