import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in);
        int[] arr = { 1,2,3,4,5,6,7,8,9,10};
        int targ = sc.nextInt();
        int start = 0;
        int end = arr.length-1;
        // System.out.println(start+" "+mid+" "+end);
        while(start<=end){
            int mid = start+(end-start)/2;
            if(arr[mid]==targ){
                System.out.println(targ+" found at index : "+mid);
                break;
            }
            else if(targ>arr[mid]){
                start=mid+1;
            }
            else{
                end = mid-1;
            }
        }
    }
}
