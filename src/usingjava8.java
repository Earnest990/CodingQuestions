import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class usingjava8 {
    public static void main(String[] args) {

        List<Integer>Numbers = Arrays.asList(1,22,3,5,66,9,8,90);

        List<Integer> Output =  Numbers.stream().filter(n->n%2==0).collect(Collectors.toList());
        System.out.println(Output);
    }
}
