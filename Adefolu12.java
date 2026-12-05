package projecteuler;


public class Adefolu12 {

 public static void main(String[] args) {

     int n = 1;

     while (true) {

         long triangular = (long) n * (n + 1) / 2;

         int divisors = countDivisors(triangular);

         if (divisors > 500) {

             System.out.println(triangular);
             break;

         }

         n++;
     }
 }

 public static int countDivisors(long number) {

     int count = 0;

     for (long i = 1; i <= number / i; i++) {

         if (number % i == 0) {

             count++;

             if (i != number / i) {
                 count++;
             }
         }
     }

     return count;
 }
}
