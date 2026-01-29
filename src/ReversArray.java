import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReversArray {
    public static void main(String[] args) {
        // Array of Integers (Object type, not primitive)
        Integer[] arr = {1, 2, 3, 4, 5};

        // Convert array to list
        List<Integer> list = Arrays.asList(arr);

        // Reverse the list
        Collections.reverse(list);
        int sum = 0;
        int oddsum = 0;

        for(int num:arr){
            if(num%2 ==0){
                sum = sum+num;



            }else{
                oddsum = oddsum+num;
            }


        }
        System.out.println(sum);//for printing even from the array
        System.out.println(oddsum);//for printing odd from array


        // Output the reversed list
        System.out.println("Reversed List: " + list);
    }
}
