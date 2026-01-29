import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Square {
    public static void main(String[] args) {
        List<Integer> newList = Arrays.asList(2,4,6,8,9);

        List<Integer> result = newList.stream().map(e->e*2).collect(Collectors.toList());
        System.out.println(result);

        int Sum = newList.stream().filter(n->n%2==0).map(n->n*2).mapToInt(n->n).sum();

        System.out.println(Sum);//filtering the even list and multipling with 2 and adding all fo them
    }
}
