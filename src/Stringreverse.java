public class Stringreverse {
    public static void main(String[] args) {
        String name = "earnest";
//        String reversed = "";
//        for(int i = name.length()-1;i>=0;i--){
//            reversed += name.charAt(i);
//
//        }
//        System.out.println(reversed);
//    }
        StringBuilder newString = new StringBuilder(name).reverse();
        System.out.println(newString);
    }
}