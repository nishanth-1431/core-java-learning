/* create a customized linked list and printing all elements */
class Node {
    int data;     // linked list has a data and a reference to the next note .
    Node next;

    Node(int data){   //we need a constructor to create a node when initiating a new node
        this.data = data;
        this.next = null;
    }
}
public class CreateLinkedList {
    public static void main(String[] args) {
        // we need to create all required nodes with the respective values
        Node n1 = new Node(9);     
        Node n2 = new Node(5);
        Node n3 = new Node(12);
        Node n4 = new Node(11);
        Node n5 = new Node(19);
        // after creating we need to link the all nodes by storing the next node's address in next var
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        //lets use a new var to represent the current node .
        Node currNode = n1;

        while(currNode!= null){  // we know that last node's next represent null . cause there is no following node for last node so its value is null . if it reaches null we can conclude it as end of node
            System.out.println(currNode.data);  // prints current data
            currNode = currNode.next;  // here where the ecurrent node become the next node . which updates the address throught the loop until null;
        }

    }
}
