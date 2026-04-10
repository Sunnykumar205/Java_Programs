import java.util.*;
import java.util.stream.*;
class Q3_find_string_length{
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("sunny","sujal gandu","tarun kumar poonea","shivam tomar"));
        Stream<String> strm = list.stream();
        List<Object> result = strm.map(n->n.charAt(0)).toList();
        // List<String> result = strm.map(n->n.capitalizeWord(0)).toList();
        // List<String> result = strm.map(n->n.toUpperCase()).collect(collectors.toList());
        System.out.println(result);
    }
}