import java.util.*;
import java.util.stream.*;
class Q06_square_isGrater_then_500{
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,25,35,29,45));
        Stream<Integer> strm = list.stream();
        strm.filter(n -> n*n>500).forEach(n->System.out.println(n));
    }
}