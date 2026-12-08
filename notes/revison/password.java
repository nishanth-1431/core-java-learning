import java.util.Scanner;

public class password {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
         int password = 1431;
        int code;
        int attempt = 0 ;
        int maxlimit = 3;
        do{ System.out.print("ENTER YOUR PASSWORD : ");
             code = sc.nextInt();
             if(password==code){
                System.out.println("ACCESS GRANTED !");
             }
             else if( attempt<maxlimit){
                System.out.println(" INCORRECT PASSWORD !! , YOU HAVE "+ (maxlimit-attempt) + "ATTEMPT LEFT");
                attempt++;
             }
             else{
                System.out.println("INCORRECT PASSWORD , YOU ARE LOCKED ");
                break;
             }
        }while(password!=code);
    }
    
}
