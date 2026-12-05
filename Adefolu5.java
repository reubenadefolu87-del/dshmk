package projecteuler;


//232792560

public class Adefolu5 {

 public static void main(String[] args) {

     long result = 1;

     for (int i = 1; i <= 20; i++) {

         result = (result / gcd(result, i)) * i;

     }

     System.out.println(result);
 }

 public static long gcd(long a, long b) {

     while (b != 0) {

         long temp = b;
         b = a % b;
         a = temp;

     }

     return a;
 }
}
