public class Twosum {
    public static void main(String[] args) {

        int[] nums = new int[]{1,2,3,4,5,6,7};
       int target = 7;
       boolean flag = false;
       int count = 0;
         for(int i =0; i<nums.length ; i++){
            for(int j = i + 1; j <nums.length;j++){
                if(target==nums[i]+nums[j]){
                    System.out.println("values: "+nums[i]+" "+nums[j]);
                    System.out.println("index : "+i+" "+j);
                    flag = true ; 
                    count++;
                }
            }
    }
    if(flag){
        System.out.println("there are "+count+" possible sets ");
    }
    else{
        System.out.println("no possible sums");
    }
}
}
