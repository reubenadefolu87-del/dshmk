package projecteuler;

public class Adefolu14 {

    public static void main(String[] args) {

        long longestChain = 0;
        long startingNumber = 0;

        for (long i = 1; i < 1000000; i++) {

            long n = i;
            long count = 1;

            while (n != 1) {

                if (n % 2 == 0) {
                    n = n / 2;
                } else {
                    n = 3 * n + 1;
                }

                count++;
            }

            if (count > longestChain) {
                longestChain = count;
                startingNumber = i;
            }
        }

        System.out.println(startingNumber);
    }
}
