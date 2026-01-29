import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class REDUCE {
    public static void main(String[] args) {
        List<Integer> NUmbers = Arrays.asList(2,4,6,7,8,22,10);
        int sum = NUmbers.stream().reduce(0,Integer::sum);
        Optional<Integer> max = NUmbers.stream().reduce(Integer::max);
        int min = NUmbers.stream().reduce(0,Integer::min);
        long count = NUmbers.stream().filter(i->i >2).count();
        Collections.sort(NUmbers);
        System.out.println(sum);
        System.out.println(max);
        System.out.println(min);
        System.out.println(NUmbers.reversed());
        System.out.println("COUNT"+count);

        List<String>string  = Arrays.asList("hello","hy","name");
        List<String> ans = string.stream().map(String::toUpperCase).collect(Collectors.toList());

        System.out.println(ans);
    }
}
