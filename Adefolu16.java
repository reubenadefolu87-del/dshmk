
package projecteuler;

import java.math.BigInteger;

public class Adefolu16 {

    public static void main(String[] args) {


        BigInteger number = BigInteger.valueOf(2).pow(1000);

        String digits = number.toString();
        int sum = 0;

        for (int i = 0; i < digits.length(); i++) {
            sum += digits.charAt(i) - '0';
        }

        System.out.println(sum);
    }
}
