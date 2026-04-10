import java.util.*;
import java.util.stream.*;
class program_01{
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(10,20,20,30,30,40,40,50,51,52,53));
        long res = list.stream().distinct().limit(5).skip(3).count();
        System.out.println(res);
    }
}