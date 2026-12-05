package projecteuler;

import java.math.BigInteger;

public class Adefolu15 {

    public static void main(String[] args) {

        BigInteger[][] grid = new BigInteger[21][21];

        for (int i = 0; i <= 20; i++) {
            grid[i][0] = BigInteger.ONE;
            grid[0][i] = BigInteger.ONE;
        }

        for (int i = 1; i <= 20; i++) {
            for (int j = 1; j <= 20; j++) {
                grid[i][j] = grid[i - 1][j].add(grid[i][j - 1]);
            }
        }

        System.out.println(grid[20][20]);
    }
}
