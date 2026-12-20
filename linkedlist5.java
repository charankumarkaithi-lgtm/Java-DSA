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
    System.out.print("enter no. of nodes:");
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
    public static int largest(Node head){
        Node temp=head;
        int max=head.data;
        while(temp!=null){
            if(temp.data<max){
                max=temp.data;
            }
            temp=temp.next;
        }
        return max;
    }
    public static Node duplicate(Node head){//sorted list
    Node prev=null;
    Node temp=head;
    while(temp!=null){
        if(prev!=null && prev.data==temp.data){
            prev.next=temp.next;
        }else{
            prev=temp;
        }
    temp=temp.next;
    }
    return prev;
}
    public static void main(String[] args){
        Node head=createlist();
        display(head);
        System.out.println(largest(head));
        duplicate(head);
        display(head);
    }
}