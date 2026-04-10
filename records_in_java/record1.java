    record Employee(int id,String name,int salary){};

public class record1 {
    public static void main(String[] args) {
        Employee em = new Employee(101,"sujal",25000);
        System.out.println(em.id());
        System.out.println(em.name());
        System.out.println(em.salary());
        System.out.println(em);
    }
}
