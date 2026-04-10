import java.util.*;
import java.util.stream.*;
class Q04_contains_letters{
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("sujal","sunny","shivan","tarun"));
        Stream<String> strm = list.stream();
        strm.filter(n-> n.contains("s")).forEach(n->System.out.println(n));
    }
}