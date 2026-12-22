// find odd and even datas in node
class Node {
    int data;     
    Node next;

    Node(int data){   
        this.data = data;
        this.next = null;
    }
}
public class OddEvenNodes {
    public static void main(String[] args) {
        Node n1 = new Node(9);     
        Node n2 = new Node(11);
        Node n3 = new Node(12);
        Node n4 = new Node(10);
        Node n5 = new Node(55);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;


        Node currNode = n1;
        int oddCount = 0;
        int evenCount = 0;

        while(currNode!= null){  
            if(currNode.data %2 ==1){
                System.out.println(currNode.data + " is odd");  
                oddCount++;
            }
            else{
               System.out.println(currNode.data+" is even");
               evenCount++;  
            }

            currNode = currNode.next; 
        }
        System.out.println("even count : "+evenCount);
        System.out.println("odd count : "+oddCount);

    }
}
