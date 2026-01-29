import java.util.HashSet;

public class onlyPositiveInt {
    public static void main(String[] args) {
        int arr[] = {-1, -2, -4, 9, 4, 5, 6, 1, 2, 3};
        HashSet<Integer> result =  missingnumber(arr);
        System.out.println("Missing numbers = "+result);
        int SmallestInt = SamllestInt(arr);
        System.out.println("Samllest postive misiing number = "+SmallestInt);
    }

    private static int SamllestInt(int[] arr) {
        HashSet<Integer>SamllSet = new HashSet<>();
        for(int num:arr){
            if(num>0){
                SamllSet.add(num);
            }
        }
        int small = 1;
        while(SamllSet.contains(small)){
            small++;
        }
        return small;
    }

    private static HashSet<Integer> missingnumber(int[] arr) {
        HashSet<Integer>Set = new HashSet<>();
        HashSet<Integer> NewmissingNumbers = new HashSet<>();
        for (int num:arr){
            if(num>0){
                Set.add(num);
            }
        }
        System.out.println("Only positive numbers = "+Set);
        int max = Set.stream().max(Integer::compareTo).orElse(0);
        for(int i = 1;i<max;i++){
            if(!Set.contains(i)){
                NewmissingNumbers.add(i);
            }
       }
return NewmissingNumbers;
    }
}
