import java.util.Arrays;
public class reverseArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,};

        // two pointer approach . time: O(n) space(1)
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            
            left++;
            right--;
        }
        System.out.println(Arrays.toString(arr));
        reverseArray1(arr);
    }



    //normal approach to reverse an array .time: O(n) , space: O(n)
    public static void reverseArray1(int[] arr1){
        int[] arr2 = new int[arr1.length];
        int n = arr1.length-1 ;
        for(int i = 0 ; i<arr1.length;i++){
            arr2[i]= arr1[n-i];
        }
      System.out.println(Arrays.toString(arr2));   
     }



}
