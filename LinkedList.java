class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;

    }
    
}
class LinkedList{
    Node head;
    public void insertAtBegining(int data){
        Node newNode=new Node(data);
        newNode.next=head;
        head=newNode;

    }
    while(temp.next!=null){
        temp=temp.next;
    }
    temp.next=newNode;
    public void insertAtEnd(int data){
        Node newNode
    }
    
}
public class LinkedList {


    LinkedList list=new LinkedList();
    list.insertAtBegining(30);
    list.insertAtBegining(20);
    list.insertAtBegining(10);
    Node temp=list.head;
    While(temp!=null){
        System.out.println(temp.data+"->");
        temp=temp.next;
    }
    System.out.println("null");
    

    
}
