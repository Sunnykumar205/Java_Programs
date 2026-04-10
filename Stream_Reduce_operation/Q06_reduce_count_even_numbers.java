import java.util.*;
import java.util.stream.*;
class Q06_reduce_count_even_numbers{
    public static void main(String[] args) {
        List<Integer>list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8));
        Optional<Integer> sum = list.stream().reduce(0,(count,b)-> {
            if(b%2==0){
                count++;
            }
            return count;
        });
        if(sum.isPresent()){
            System.out.println(sum.get());
        }
    }
}