class Linkedlist{
    class Node{
        int data;
        Node next;
    Node(int data){
        this.data=data;
        this.next=null;
        }
    }
    public Node mergelist(Node head1,Node head2){
        Node dummy=new Node(-1);
        Node temp=dummy;
        while(head1!=null && head2!=null){
            if(head1.data<=head2.data){
                temp.next=head1;
                head1=head1.next;
            }else{
                temp.next=head2;
                head2=head2.next;
            }
            temp=temp.next;
        }
        if(head1!=null){
            temp.next=head1;
        }
        if(head2!=null){
            temp.next=head2;
        }
        return dummy;
    }
    public void display(Node head){
        Node temp=head;
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        while(temp!=null){
            System.out.println(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("Null");
    }
}
class Main{
    public static void main(String[] args){
        Linkedlist list=new Linkedlist();
        Node head1=new Node(10);
        head1.next=new Node(30);
        head1.next.next=new Node(50);

        Node head2=new Node(20);
        head2.next=new Node(40);
        head2.next.next=new Node(60);

        System.out.println("1st list");
        display(head1);

        System.out.println("2st list");
        display(head2);
        
        Node result=mergelist(head1,head2);
        display(result);
    }
}