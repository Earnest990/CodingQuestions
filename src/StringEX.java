public class StringEX {
    public static void main(String[] args) {
        String x = "abc";
        String b = "abc";

       String name =  x.concat(b);
       String name2 = name.concat("Hello");

        System.out.println(name2);//String is Immutable
        System.out.print(x);

    }
}
