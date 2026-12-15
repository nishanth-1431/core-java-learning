import java.util.*;
public class RepeatingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 1,2,3,3,6,5,3,2};
        Set<Integer> seen = new HashSet<>(); 
        Set<Integer> repeat = new LinkedHashSet<>(); 
for(int x : arr){
        if(!seen.add(x)){
            repeat.add(x);
        }
        seen.add(x);
    }    
    
    System.out.print(" enter a nth repeating element : ");
    int n = sc.nextInt();
    int count = 0 ;
if(n<=repeat.size() && n > 0 ){
    for(int num : repeat){
        count++;
        if(count==n){
                System.out.printf(" %d repeating element of array is %d",n,num);
        }
    }
}else{
    System.out.println(" there is no "+n+" repeating element in array");
    System.out.println(" total repeating elements are : "+repeat.size());
}
    
}
}
