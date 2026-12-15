public class FrequencyOfArray {
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,4,4,5,6};
        boolean[] visit = new boolean[arr.length];
            for(int i =0; i<arr.length ; i++){
                if(visit[i]==true){
                    continue;
                }
                int count = 1;
            for(int j = i + 1; j <arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                    visit[j]=true;
                }
            }
            System.out.println("value "+ arr[i] + "appeared + "+count);

       }
    }
}
    

