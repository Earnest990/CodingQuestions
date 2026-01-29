import java.util.Arrays;

public class SecondLargest {

    public static void main(String[] args) {

        int[] arr1 = {10,20,40,80,90,40,9,5};

        int largest = arr1[0];
        int num = 0;


        Arrays.sort(arr1);

        int secondLargest = arr1[arr1.length-2];
        System.out.println(secondLargest);

        int largest2 = arr1[arr1.length-1];

        System.out.println(largest2);

        int result =largestNumber(arr1);

        System.out.println(result);

    }

    private static int largestNumber(int[] arr1) {
        int larg = arr1[0];

        for(int num:arr1){
            if(num>larg){
                larg  =num;
            }
        }
        return larg;
    }
}
