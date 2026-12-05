
package projecteuler;

import java.math.BigInteger;

public class Adefolu20 {

    public static void main(String[] args) {

        // Answer: 648

        BigInteger factorial = BigInteger.ONE;

        for (int i = 1; i <= 100; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }

        String digits = factorial.toString();
        int sum = 0;

        for (int i = 0; i < digits.length(); i++) {
            sum += digits.charAt(i) - '0';
        }

        System.out.println(sum);
    }
}
