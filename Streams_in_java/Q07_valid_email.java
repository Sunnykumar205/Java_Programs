import java.util.*;
import java.util.stream.*;
class Q07_valid_email{
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("sujal@gmail.com","sunny@gmail","shivan@gmail.con","tarun@con.com"));
        Stream<String> strm = list.stream();
        strm.filter(n-> n.contains("@") && n.contains(".")).forEach(n->System.out.println(n));
    }
}