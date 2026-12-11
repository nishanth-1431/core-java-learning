/* finds sum of column , row , diagonal and inverse diagonal of a 2d array matrix  */
import java.util.Scanner;

public class TwoDarray {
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
         int idsum = 0;                              //creates a variable to store the sum of inverse diagonal elements in a 2d array
         int dsum = 0;                               //creates a variable to store ths sum of diagonal elements in a 2d array

        for(int i = 0 ; i<n;i++){
            int sum = 0 ;                            //variable to store the sum of elements in a row
            int csum = 0;                            //variable to store sum of elements in a column
        for(int j = 0 ; j<n;j++){
            sum+= arr[i][j];
            csum+= arr[j][i];
            if(i==j){
            idsum+=arr[i][n-j-1];
            dsum += arr[i][i];
            }
        }

        System.out.println(i+1 +" row Sum :"+sum);
        System.out.println(i+1 +" column sum :"+csum);
    }
        System.out.println("diagonal sum :"+dsum);
        System.out.println("inverse diagonal sum :"+idsum);
    }

    }



