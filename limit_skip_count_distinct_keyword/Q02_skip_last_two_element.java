import java.util.*;
import java.util.stream.*;
class Q02_skip_last_two_element{
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(10,20,20,30,30,40,40,50,51,52,53));
        list.stream().limit(list.size()-2).forEach(n->System.out.println(n));
    }
}