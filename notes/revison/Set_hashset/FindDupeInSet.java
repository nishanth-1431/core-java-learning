import java.util.*;
public class FindDupeInSet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 1,2,3,3,6,5,3,2};
        Set<Integer> unique = new HashSet<>(); 
        Set<Integer> duplicate = new HashSet<>(); 
for(int x : arr){
        if(!unique.add(x)){
            duplicate.add(x);
        }
        unique.add(x);
    }    
    System.out.println(unique);
    System.out.println(duplicate);
}
}
