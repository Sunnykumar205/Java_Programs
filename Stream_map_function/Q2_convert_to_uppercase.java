import java.util.*;
import java.util.stream.*;
class Q2_convert_to_uppercase{
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("sunny","sujal","tarun","shivam"));
        Stream<String> strm = list.stream();
        List<String> result = strm.map(n->n.toUpperCase()).toList();
        // List<String> result = strm.map(n->n.toUpperCase()).collect(collectors.toList());
        System.out.println(result);
    }
}