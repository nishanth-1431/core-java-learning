import java.util.Scanner;

public class TraverseOfmatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter size of matrix : "); 
        int n = sc.nextInt();                        // which gets the size of array fromthe user n x n 
        int[][] arr = new int[n][n];                 // creates a new array in a given dimension
        System.out.print("enter values : ");
        for(int i = 0 ; i<3;i++){
            for(int j = 0 ; j<3;j++){
                arr[i][j] = sc.nextInt();            //this loop gets the each value of column and row from the user
            }
        }
        for(int i = 0 ; i<n;i++){  
        for(int j = i +1 ; j<n;j++){
            int temp = arr[i][j];
            arr[i][j]=arr[j][i];
            arr[j][i] = temp;
            }
        }
        for(int i = 0 ; i<n;i++){
            for(int j = 0 ; j<n;j++){
                System.out.print(" "+arr[i][j]);           //this loop gets the each value of column and row from the user
            }
            System.out.println();
        }

    }
}
