import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UsingStream {
    public static void main(String[] args) {
        List<List<String>>names = Arrays.asList(
                Arrays.asList("HTML","JS","CSS"),
                Arrays.asList("React","SQL","CSS"),
                Arrays.asList("HTML","JS","JAVA"));

        List<String>finalOutput = names.stream().flatMap(name->name.stream()).distinct().collect(Collectors.toList());

        System.out.println(finalOutput);
        List<String> newSkill = finalOutput.stream().filter(s->s.startsWith("H")).collect(Collectors.toList());
        System.out.println(newSkill);


    }
}
