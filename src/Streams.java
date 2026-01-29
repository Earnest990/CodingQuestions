import java.util.*;
import java.util.stream.Collectors;

public class Streams {
    public static void main(String[] args) {
//        List<String> names = Arrays.asList("Raju","Rajesh","Naveen","Dileep");
//       //List<String>finalOutput =  names.stream().filter(n->n.length()>4).collect(Collectors.toList());
//        Map<Integer,Long>finalOutput = names.stream().collect(Collectors.groupingBy(String::length,Collectors.counting()));

//
//         List<Integer>Numbers= Arrays.asList(1,2,4,5,6,7,8);
////        List<Integer> num = Numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).limit(1).collect(Collectors.toList());
//        List<Integer> num = Numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).limit(1).collect(Collectors.toList());
//       System.out.println(num);

        String str ="Raju is good boy raju is good singer ";

        List<String>NewStr = Arrays.stream(str.split(" ")).map(String::toLowerCase).distinct().sorted().collect(Collectors.toList());
        System.out.println(NewStr);

    }
}
