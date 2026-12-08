public class switch_case {
    public static void main(String[] args) {
        // int day = 3;
        // switch(day){
        //     case 0: 
        //         System.out.println("Sunday");
        //         break;
        //     case 1: 
        //         System.out.println("Monday");
        //         break;
        //     case 2: 
        //         System.out.println("Tuesday");
        //         break;
        //     case 3: 
        //         System.out.println("Wednesday");
        //         break;
        //     case 4: 
        //         System.out.println("Thursday");
        //         break;
        //     case 5: 
        //         System.out.println("Friday");
        //         break;
        //     case 6: 
        //         System.out.println("Saturday");
        //         break;
        // }

            //LABELLED BREAK
        // Outer:
        // for(int i=1; i<=5; i++, System.out.println()){
        //     System.out.print(i + " = ");
            
        //     Nested:
        //     for(int j=1; j<=3; j++){
        //         System.out.print(j + " ");
        //         if(j==2) break Outer;
        //     }
        // }
        
        /**
         * 3    011  12  1100
         * 5    101   8  1000
         * 9   1001   4  0100
         * 
         * 
         * 13  1101   2  0010
         * 17 10001  16 10000
         *        1         1
         * 
         */

        // for(int i=1; i<=10; i++){
        //     if((i&1)==1)continue;

        //     System.out.print(i + " ");
           
        // }

        Outer:
        for(int i=1; i<=5; i++, System.out.println()){
            System.out.print(i + " = ");
            
            Nested: 
            for(int j=1; j<=3; j++){
                if(j==2) continue Outer; 
                System.out.print(j + " ");
            }
        }
        int age = 10; 
        
    }
}




