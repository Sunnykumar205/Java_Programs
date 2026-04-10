import java.util.*;
import java.util.stream.*;
class Q05_reduce_concatinate{
    public static void main(String[] args) {
        List<String>list = new ArrayList<>(Arrays.asList("b","s","w","h","a","d","j"));
        Optional<String> sum = list.stream().reduce((a,b)->a+=b);
        if(sum.isPresent()){
            System.out.println(sum.get());
        }
    }
}