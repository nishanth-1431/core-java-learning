import java.util.ArrayList;
import java.util.Scanner;

public class checkIfexist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements : ");
        int n = sc.nextInt();
        var list = new ArrayList<Integer>();
        for(int i = 0 ; i<n ; i++){
            list.add(sc.nextInt());
        }

        System.out.print("Enter a element to check if it exists : ");
        int target = sc.nextInt();
        int index= list.indexOf(target);
        if(index==-1){
            System.out.println("not exist");
            return;
        }
        System.out.println("the value exist in the list on index of  "+ index);
    }
}
