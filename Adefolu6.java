package projecteuler;


public class Adefolu6 {

 public static void main(String[] args) {

     int sum = 0;
     int sumOfSquares = 0;

     for (int i = 1; i <= 100; i++) {

         sum += i;

         sumOfSquares += i * i;

     }

     int squareOfSum = sum * sum;

     int difference = squareOfSum - sumOfSquares;

     System.out.println(difference);
 }
}
