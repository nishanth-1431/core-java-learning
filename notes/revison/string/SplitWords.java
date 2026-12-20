public class SplitWords {
    public static void main(String[] args) {
        String str = "hi my name is nishanth";
        String[] arr = str.split(" ");
        int wordcount = arr.length;
        for (int i = arr.length - 1 ; i>=0 ; i--) {
            System.out.print(arr[i]+" ");
        }
        System.out.printf("\ngiven string has %d words",wordcount);
    }
}
