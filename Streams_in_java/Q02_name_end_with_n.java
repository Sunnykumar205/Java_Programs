import java.util.*;
import java.util.stream.*;
class Q02_name_end_with_n{
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("sujal","sunny","shivan","tarun"));
        Stream<String> strm = list.stream();
        strm.filter(name -> 'n'==name.charAt(name.length()-1)).forEach(n->System.out.println(n));
    }
}