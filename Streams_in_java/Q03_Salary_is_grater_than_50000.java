import java.util.*;
import java.util.stream.*;
class Q03_Salary_is_grater_than_50000{
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(70000,75000,20000,85000,50001));
        Stream<Integer> strm = list.stream();
        strm.filter(s-> s>50000).forEach(n->System.out.println(n));
    }
}