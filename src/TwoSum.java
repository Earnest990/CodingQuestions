public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {2,7,19,20};
        int target = 9;
        int[] result= findtwoSum(arr,target);

        if(result.length ==2){
            System.out.println("Indeices = " + result[0] + " " + result[1]);
        }
    }

    private static int[] findtwoSum(int[] arr, int target) {

        for(int i = 0;i<arr.length;i++){
            for(int j =i+1;j<arr.length;i++){

                if(arr[i]+arr[j] ==target){
                    return  new int[] {i,j};
                }

            }
        }
        return new int[] {};
    }
}
