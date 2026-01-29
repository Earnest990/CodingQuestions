import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class Occurance {
    public static void main(String[] args) {
        String text = "I love inida I have a teacup";

        Map<String,Long>output = Arrays.stream(text.split(" ")).collect(Collectors.groupingBy(word->word,Collectors.counting()));

        System.out.println(output);
    }
}
