public class EvenOddCount {
    public static void main(String[] args) {
        int[] numbers = {10, 15, 20, 25, 30};
        int even = 0;
        int odd = 0;

        for (int n : numbers) {
            if (n % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }
}
