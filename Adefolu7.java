package projecteuler;


public class Adefolu7 {

 public static void main(String[] args) {

     int count = 0;
     int number = 2;

     while (count < 10001) {

         if (isPrime(number)) {
             count++;
         }

         number++;
     }

     System.out.println(number - 1);
 }

 public static boolean isPrime(int n) {

     if (n < 2) {
         return false;
     }

     for (int i = 2; i <= n / i; i++) {

         if (n % i == 0) {
             return false;
         }
     }

     return true;
 }
}
