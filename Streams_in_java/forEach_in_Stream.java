import java.util.*;
import java.util.stream.*;
class forEach_in_Stream{
    public static void main(String[] args) {
        // List list = new ArrayList<>();
        // list.add("hello");
        // list.add(1);
        // list.add(2);
        // list.add(3);
        // list.add(4);
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5));
        Stream<Integer> st = list.stream();
        st.filter(n-> n%2!=0).forEach(System.out::println);
        //using array creating stream API
        // int[] arr = {1,2,3,4,5,6};
        // IntStream strm = Arrays.stream(arr);
        // strm.forEach(n->System.out.println(n));
    }
}