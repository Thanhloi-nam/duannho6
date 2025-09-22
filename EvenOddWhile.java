public class EvenOddWhile {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 10) {
            if (i % 2 == 0) {
                System.out.println(i + " la so chan");
            } else {
                System.out.println(i + " la so le");
            }
            i++;
        }
    }
}
