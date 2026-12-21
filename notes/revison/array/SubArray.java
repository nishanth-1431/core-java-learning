/* Sliding window bruteforce methord */
public class SubArray {
    public static void main(String[] args) {
        int[] arr = {1,3,2,7,0,5,99};
        int maxsum = 0;
        int k = 3;
        for( int i = 0 ; i <= arr.length - k ; i++ ){  // this loop slides the window until length - k  . note : here the length-k prevents index out of bounds exception. 
            int sum = 0;   // this sum acts as a window sum 
            for(int j =  i ; j< i + k ;j++ ){      // here the j starts from the i and goes till i + k which creates a window of k length .
                sum+=arr[j];
            }
            maxsum = Math.max(maxsum, sum);
        }
        System.out.println(maxsum);
    }
}
