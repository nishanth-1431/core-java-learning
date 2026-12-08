/* find the square of count of prime numbers between the given range 
 */
import java.math.*;
import java.util.Scanner;
public class PrimeNumbers{
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter start number: ");
        int start = sc.nextInt();                          // get start value
        System.out.print("enter end number: ");
        int end = sc.nextInt();                           // end value
        int count = 0 ;                                   //used to count the number of prime numbers within the range (start to end)

        for(int i = start ; i <= end;i++){
          boolean isprime = true;
          if(i<=1){
            continue;
          }
          for(int j = 2 ; j < i ; j++){
            if(i%j==0){
              isprime=false;
              break;
            }
          }
          
          if(isprime){
            count++;
          }
        }
        System.out.println("total count of prime number between the range is "+count);
        System.out.println("square of count of prime number is "+ (int)Math.pow(count,2));
        }
    }
  
// Prime numbers using methords
    //    public static boolean isPrime(int num){
    // if(num<=1){
    //         return false;
    //     }
    // for(int i = 2 ;i < num; i++ ){
    //     if(num%i==0){
    //         return  false ;
    //     }
    // }
    //    return true;
    // }
                


