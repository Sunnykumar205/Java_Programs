import java.util.*;
import java.util.stream.*;
class Q1_multiply_list_number{
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5));
        Stream<Integer> strm = list.stream();
        List<Integer> result = strm.map(n->n*n).toList();
        System.out.println(result);
    }
}