import java.util.HashSet;
import java.util.Set;

public class SubSet {
    public static void main(String[] args) {
        int[] arr1 = {2,4,6,7,8};
        int[] arr2 ={4,5,6};

        printInterset(arr1,arr2);

    }

    private static void printInterset(int[] arr1, int[] arr2) {
        HashSet<Integer> set = new HashSet<>();

//       for (int i = 0;i<arr1.length;i++){
//           set.add(arr1[i]);
//        }
        for(int num:arr1){
            set.add(num);
        }
//        for(int i = 0;i<arr2.length;i++){
//            if(set.contains(arr2[i])){
//                System.out.println(arr2[i]);
//            }
        for(int num:arr2){
            if(!set.add(num)){
                System.out.print(num + " ");
            }
        }

    }
}
