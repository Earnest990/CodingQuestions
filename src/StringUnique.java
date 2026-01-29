import java.util.HashSet;
import java.util.Set;

public class StringUnique {
    public static void main(String[] args) {
        String str = "Earn";
        boolean result = findcrtstring(str);
        System.out.println(result);

    }

    private static boolean findcrtstring(String str) {
        Set<String> names = new HashSet<>();
        for(char name:str.toCharArray()){
            names.add(String.valueOf(name));


        }
        System.out.println(names);
        if(names.size() ==str.length()){
            return true;
        }else{
            return false;
        }
    }
}
