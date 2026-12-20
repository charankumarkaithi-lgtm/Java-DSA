class Linkedlist{
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("Null");
    }
    public static int sum(Node head){
        Node temp=head;
        int sum=0;
        while(temp!=null){
            sum=sum+temp.data;
            temp=temp.next;
        }
        return sum;
    }
    public static void main(String[] args){
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        display(head);
        System.out.println(sum(head));
    }
}