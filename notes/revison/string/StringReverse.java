import java.util.Scanner;

public class StringReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string : ");
        String word = sc.next();
        String reverse = "";
        for(int i = word.length()-1 ; i >= 0;i--){
            reverse += word.charAt(i);
        }
        if(word==reverse){
            System.out.println("the given string is a palindrome");
        }
        System.out.println(reverse);
    }
}
