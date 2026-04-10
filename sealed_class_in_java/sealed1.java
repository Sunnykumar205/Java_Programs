
sealed class Person permits Employee,Student{
void show(){
    System.out.println("this is the person parent");
}

}
final class Employee extends Person{
void display(){
    System.out.println("this is display from emp child");
}
}
non-sealed class Student extends Person{
void againShow(){
    System.out.println("this is student object ");
}
}
public class sealed1 {
    public static void main(String[] args) {
     Person p1 = new Employee();
     Person p2 = new Student();
     Student s1 = new Student();
     Employee e1 = new Employee();
        s1.againShow();
        e1.display();
        p1.show();
        p2.show();
    }
}
