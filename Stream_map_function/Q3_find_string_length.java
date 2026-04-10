import java.util.*;
import java.util.stream.*;
class Q3_find_string_length{
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("sunny","sujal gandu","tarun kumar poonea","shivam tomar"));
        Stream<String> strm = list.stream();
        List<Integer> result = strm.map(n->n.length()).toList();
        // List<String> result = strm.map(n->n.toUpperCase()).collect(collectors.toList());
        System.out.println(result);
    }
}