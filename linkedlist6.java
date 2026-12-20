import java.util.HashSet;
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
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("Null");
    }
    public static Node duplicate(Node head){//for unsorted list
    HashSet<Integer> list=new HashSet<>();
    Node prev=null;
    Node temp=head;
    while(temp!=null){
        if(list.contains(temp.data)){
            prev.next=temp.next;
        }else{
            list.add(temp.data);
            prev=temp;
        }
        temp=temp.next;
    }
    return head;
}
public static Node reverselist(Node head){
        Node prev=null;
        Node temp=head;
        Node next=null;
        while(temp!=null){
            next=temp.next;
            temp.next=prev;
            prev=temp;
            temp=next;
        }
        return prev; 
    }
    public static void main(String[] args){
        Node head=createlist();
        display(head);
        head=reverselist(head);
        display(head);
        head=duplicate(head);
        display(head);
    }
}