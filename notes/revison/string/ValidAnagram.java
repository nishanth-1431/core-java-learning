/* Find the valid anagram of a given string .
 */

import java.util.Scanner;

public class ValidAnagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String 1: ");
        String s = sc.next().toLowerCase();

        System.out.println("Enter a String 1: ");
        String t = sc.next().toLowerCase();

        if(s.length()!=t.length()){
            System.out.printf( "%s and %s is not a anagram",s,t);
            return;
        }

        int[] freq = new int[26];
        for(int i = 0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
            freq[t.charAt(i)-'a']--;
        }
        for(int num : freq){
            if(num!=0){
                System.out.printf( "%s and %s is not a anagram",s,t);
                return;
            }
        }
        System.out.printf( "%s and %s is a anagram",s,t);
    }
}
