/* check if the number is a spynumber or not .
spy number is a number which the (sum of each digits of a number and product of each digits of number) should be equal .
 */
import java.util.Scanner;

public class SpyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int num = sc.nextInt();                       //gets a number from the user
        int temp = num;                               //copy the num to the temp(variable)
        int sum = 0;                                  //initiates sum variable to store the sum of each digits
        int product = 1;                             //initiates product variable to store the product of each digits

        while(temp>0){                               //this loop runs till the last digit is executed and excluded
            int digit = temp%10;                     //store the last digit inside the digit 
            sum+=digit;                              //adds the digits to the sum variable
            product*=digit;                          // multiply the digits and stores in product
            temp/=10;                                //excludes the executed last digit
        }
        if(sum==product){                            //checks if the sum and product of each digits are equal and prints if it is spy number or not
            System.out.println("given number is a Spy number");
        }
        else{
            System.out.println("given number is not a Spy number");
        }
    }
}
