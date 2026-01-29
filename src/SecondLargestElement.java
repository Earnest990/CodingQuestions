import java.util.Arrays;
import java.util.Collections;

public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr2 = {20,40,90,99,50,60,70};

        Arrays.sort(arr2);
        int result =arr2[arr2.length-2];
        System.out.println(result);
    }
}
