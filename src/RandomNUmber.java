import java.util.Random;

public class RandomNUmber {
    public static void main(String[] args) {
        int[] arr = {1,2,3,10,22,14,15};
        Random random = new Random();
        int randomIndex = random.nextInt(arr.length);
        System.out.println(arr[randomIndex]);
    }
}
