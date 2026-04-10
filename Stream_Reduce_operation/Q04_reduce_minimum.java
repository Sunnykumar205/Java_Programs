import java.util.*;
import java.util.stream.*;
class Q04_reduce_minimum{
    public static void main(String[] args) {
        List<Integer>list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7));
        Optional<Integer> sum = list.stream().reduce((a,b)->a<b?a:b);
        if(sum.isPresent()){
            System.out.println(sum.get());
        }
    }
}