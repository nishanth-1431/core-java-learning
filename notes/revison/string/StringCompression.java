public class StringCompression {
    public static void main(String[] args) {
        String s = "aaabbccaa";
        StringBuilder compressed = new StringBuilder();
        int count = 0 ;
        for(int i = 0; i <s.length() ; i++){
            count++;
            if(i+1>=s.length()||s.charAt(i)!=s.charAt(i+1)){
                compressed.append(s.charAt(i));
                compressed.append(count);
                count = 0;

            }
        }
        System.out.println(compressed);
    }
}
