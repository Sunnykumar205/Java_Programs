import java.util.*;
import java.util.stream.*;
class Q01_divisible_By_3_but_not_by_5{
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,15,18,20));
        Stream<Integer> strm = list.stream();
        strm.filter(n-> n%3==0 && n%5!=0).forEach(n->System.out.println(n));
    }
}