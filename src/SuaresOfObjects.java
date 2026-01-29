import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SuaresOfObjects {
    public static void main(String[] args) {
//        List<Integer> list = Arrays.asList(20,9,40,4,7,50,2,22);
//        List<Integer> list2 =list.stream().filter(e->e%2==0).collect(Collectors.toList());
//        System.out.println(list2);//finding even  numbers
//        List<Integer> list4 =list.stream().filter(e->e%2==0).map(e->e*e).collect(Collectors.toList());
//        System.out.println(list4);//finding the even number's square
        List<String>names = Arrays.asList("Earnest","Rajesh","Naveen","Raju");
        names.forEach(name->System.out.println(name));

    }
}
