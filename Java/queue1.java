class Queue{
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    Node front=null;
    Node rear=null;
    public void enqueue(int data){
        Node newnode=new Node(data);
        if(front==null){
            front=newnode;
            rear=newnode;
        }else{
            rear.next=newnode;
            rear=newnode;
        }
    }
    public void dequeue(){
        if(front==null){
            System.out.println("Queue is empty");
            return;
        }
        if(front==rear){
            front=null;
            rear=null;
        }else{
            front=front.next;
        }
    }
    public void display(){
        if(front==null){
            System.out.println("queue is empty");
            return;
        }
        Node temp=front;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public boolean isEmpty(){
        return front==null;
    }
    public int peek(){
        if(front==null){
            System.out.println("queue is empty");
            return -1;
        }
        return front.data;
    }
    public int size(){
        int count=0;
        Node temp=front;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        return count;
    }}
class Main{
    public static void main(String[] args){
        Queue q=new Queue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.display();
        q.dequeue();
        q.display();
        System.out.println(q.isEmpty());
        System.out.println(q.peek());
        System.out.println(q.size());
    }
}