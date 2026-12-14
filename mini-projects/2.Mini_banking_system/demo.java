import java.util.Scanner;

class User{

  private String userName;
  private String password;

  public String getUserName() {
      return userName;
  }
  public String getPassword() {
      return password;
  }
  public void setPassword(String password) {
      this.password = password;
  }
  public void setUserName(String userName) {
      this.userName = userName;
  }
}
class Account extends User {
    private int balance;

    public int getbalance(){
        return balance;
    }

    public boolean authenticate(String password) {
        return this.getPassword().equals(password);
    }

    public boolean withDraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
    public boolean deposit(int amount){
        if(amount>0){
        balance+=amount;
        return true;
    }
    return false;

    }

}




public class demo {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Account nish = new Account();
    boolean running = true;
while(running){
    System.out.println("----------Banking System----------");
    System.out.println("         choose a service         ");
    System.out.println(" 1. user name \n 2. Password \n 3. withdraw/Deposit \n 4. Exit System ");
    System.out.print(" Enter a Choice : ");
    int choice = sc.nextInt();
    switch (choice) {
        case 1:
            System.out.println("-------- User name ------ ");
            System.out.println(" 1. create a Username \n 2. get user name \n 3. back ");
            System.out.print(" Enter a Choice : ");
            int UsernameChoice = sc.nextInt();
            switch (UsernameChoice) {
                case 1:
                    System.out.println(" Enter your username : ");
                    nish.setUserName(sc.next());
                    break;
                case 2:
                    System.out.println("your username is "+ nish.getUserName());
                    break;
                case 3 :
                    break;
                default:
                    System.out.println(" invalid Choice !");
                    break;
            }
            break;
        case 2:
            System.out.println("-------- Set Password ------ ");
            String p1 = "" ;
            String p2 = "";
            int trys = 0 ;
            
            do{

                if(trys>0){
                    System.out.println(" Password mismatch !");
                }

            System.out.print(" \n Enter your password : ");
             p1 = sc.next();
            System.out.print("\n Enter your password again : ");
             p2 = sc.next();

             trys++;
            }while(!p1.equals(p2));
            nish.setPassword(p2);
            break;
        case 3:
            if(nish.getPassword()!=null && nish.getUserName()!=null){

            System.out.println("-------- withdraw/Deposit ------ ");
            System.out.println(" 1. withdraw money  \n 2. Deposit money \n 3. check Balance ");

            System.out.print(" Enter a Choice : ");
            int accountChoice = sc.nextInt();

            System.out.print(" Enter your password : ");
            String pass = sc.next(); 

            if(nish.authenticate(pass)){ 
                    switch (accountChoice) {
                        case 1:

                            System.out.print(" authentication Successful\n");
                            System.out.print(" Enter your money of withdraw : ");
                            int withdrawnMoney = sc.nextInt();

                            if(nish.withDraw(withdrawnMoney)){
                            System.out.printf(" %d successfully withdrawn from your account \n",withdrawnMoney);
                            System.out.println(" Account balance : "+nish.getbalance());
                        }else if(withdrawnMoney<=0){
                            System.out.println(" invalid amount !");
                        }
                        else{
                            System.out.println(" Withdraw Failed ! insufficient balance");
                        }
                            break;
                        case 2:
                            System.out.print(" authentication Successful\n");
                            System.out.print(" Enter your money to deposit : ");

                            int depositMoney = sc.nextInt();
                            if(nish.deposit(depositMoney)){

                            System.out.printf(" %d successfully deposited to your account \n", depositMoney );
                            System.out.println(" Account balance : "+ nish.getbalance());
                            }else{
                                System.out.println(" negative or nil amount can't be deposited  ");
                            }
                                        
                            break;
                        case 3:
                            System.out.println(" Account balance : "+ nish.getbalance());
                            break;
                        default:
                            System.out.println(" invalid choice !");
                            break;
                    
                    }
                }
                else{
                    System.out.println("Access denied ! wrong password");
                }
            }
            else{
                System.out.println(" Set password and username before entering console");
            }
                break;
        case 4:
            System.out.print(" do you want to exit (Y/N) :");
            String exitStatus = sc.next().toUpperCase();
            if(exitStatus.equals("Y")){
            System.out.println(" thanks you for visiting !");
            running = false;
            }
            break;
        default:
            System.out.println(" Invalid Choice !");
            break;
    }
}
}    
}