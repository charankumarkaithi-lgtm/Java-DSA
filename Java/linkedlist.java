class LinkedList{
    Node head;
    class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public void addFirst(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;
    }
    public void addLast(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnode;
    }
    public void printList(){
        if(head==null){
            System.out.print("list is empty");
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("Null");
    }
    public void deleteFirst(){
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        head=head.next;
    }
    public void deleteLast(){
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        if(head.next==null){
            head=null;
            return;
        }
        Node secondlast=null;
        Node lastnode=head;
        while(lastnode.next!=null){
            secondlast=lastnode;
            lastnode=lastnode.next;
        }
        secondlast.next=null;
    }
    public boolean search(int value){
        Node temp=head;
        while(temp!=null){
            if(temp.data==value){
                return true;
            }
            temp=temp.next;
        }
        return false;
    }
    public int count(){
        int count=0;
        Node temp=head;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        return count;
    }
    public Node insertAtPosition(int data,int position){
        Node newnode=new Node(data);
        if(position<1){
            return head;
        }
        if(position==1){
            newnode.next=head;
            head=newnode;
            return head;
        }
        Node temp=head;
        for(int i=1;i<position-1;i++){
            temp=temp.next;
        }
        if(temp==null){
            return head;
            }
        newnode.next=temp.next;
        temp.next=newnode;
        return head;
    }
    public Node deleteByValue(int value){
        if(head==null){
            return null;
        }
        if(head.data==value){
            return head.next;
        }
        Node temp=head;
        Node prev=null;
        while(temp!=null && temp.data!=value){
            prev=temp;
            temp=temp.next;
        }
        if(temp!=null){
            prev.next=temp.next;
        }
        return head;
    }
    public Node reverseList(){
        Node prev=null;
        Node curr=head;
        Node next=null;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
        return head;
    }
}
class Main{
public static void main(String[] args){
    LinkedList list=new LinkedList();
    list.addFirst(20);
    list.addFirst(10);
    list.printList();
    list.addLast(30);
    list.addLast(40);
    list.addLast(50);
    list.printList();
    list.deleteFirst();
    list.printList();
    list.deleteLast();
    list.printList();
    System.out.println(list.search(80));
    System.out.println(list.count());
    list.insertAtPosition(35,3);
    list.printList();
    list.deleteByValue(40);
    list.printList();
    list.reverseList();
    list.printList();
}}