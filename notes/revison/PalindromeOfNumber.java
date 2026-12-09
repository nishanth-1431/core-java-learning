import java.util.Scanner;

public class PalindromeOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.println("Enter a number");
         int num = sc.nextInt();
         int temp = num;
         int rev = 0;
         while(temp>0){
            int digit = temp%10;
            rev = (rev*10)+digit;
            temp/=10;
         }
         if(num == temp){
            System.out.print("is palindrome ");
         }
         else{
            System.out.println("not a palindrome");
         }
    }
}
