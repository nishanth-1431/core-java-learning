import java.util.Scanner;

public class Amstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number :"); 
        int num = sc.nextInt();               //gets input number from the user
        int temp = num ;                      //creates a temprovary variable to store the input value 

        int count = (int)Math.log10(num) + 1;  // we need to count the digits of the input number . we can achieve by taking log 10 for num a + 1
        int sum = 0;                          // created a sum (variable ) to find the sum of all digits after finding power

        while(num>0){                          //this loop runs till the last digit is checked and excluded
            int digit = num%10;                //digit variable is used to extract the final digit using finding modulus(%) of 10
            sum+= (int) Math.pow(digit,count);  // finds the power of each digits and adds it in sum.
            num = num/10;                      // eliminates the last value
        }
        if(sum==temp){                         //checks if the sum and user's value is same . if yes amstrong , if no not a amstrong
            System.out.println("amstrong");
        }
        else{
            System.out.println("not a amstrong");
        }


    }
}
