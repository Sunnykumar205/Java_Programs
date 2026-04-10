import java.util.*;
import java.util.stream.*;
class Q01_first_5_v_even_element{
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(10,20,20,30,30,40,40,50,51,52,53));
        list.stream().filter(n->n%2==0).limit(5).forEach(n->System.out.println(n));
    }
}