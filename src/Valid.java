public class Valid {
    public static void main(String[] args) {
        int num = 10;


        boolean result = isvalid(num,0,100);
        System.out.print(result);
    }

    private static boolean isvalid(int num, int i, int i1) {
        return num >i&& num<i1;
    }
}
