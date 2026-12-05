package projecteuler;


public class Adefolu4 {

 public static void main(String[] args) {

     int largest = 0;

     for (int i = 100; i <= 999; i++) {

         for (int j = 100; j <= 999; j++) {

             int product = i * j;

             String number = String.valueOf(product);
             String reversed = new StringBuilder(number).reverse().toString();

             if (number.equals(reversed)) {

                 if (product > largest) {
                     largest = product;
                 }
             }
         }
     }

     System.out.println(largest);
 }
}
