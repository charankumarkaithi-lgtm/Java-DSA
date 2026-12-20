import java.util.*;
class Main{
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static Scanner sc=new Scanner(System.in);
    public static Node createlist(){
        Node head=null;
        Node tail=null;
        System.out.println("enter no. of nodes:");
        int n=sc.nextInt();
        System.out.println("enter data:");
        for(int i=0;i<n;i++){
            int data=sc.nextInt();
            Node newnode=new Node(data);
            if(head==null){
                head=newnode;
                tail=newnode;
            }else{
                tail.next=newnode;
                tail=newnode;
            }
        }
        return head;
    }
    //swaping
public static Node sorting(Node head){
    Node temp=head;
    while(temp!=null){
        Node curr=temp.next;
        while(curr!=null){
            if(temp.data > curr.data){
                int swap=temp.data;
                temp.data=curr.data;
                curr.data=swap;
            }
            curr=curr.next;
        }
        temp=temp.next;
    }
    return head;
}
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("Null");
    }

    public static void main(String[] args){
        Node head=createlist();
        display(head);
        sorting(head);
        display(head);
    }}