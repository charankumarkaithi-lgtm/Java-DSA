class Main{
    static class Queue{
        static int arr[];
        static int size;
        static int front=-1;
        static int rear=-1;
        Queue(int size){
            arr=new int[size];
            this.size=size;
        }
    public static void add(int data){
        if(rear==size-1){
            System.out.println("queue is full");
            return;
        }
        if(front==-1){
            front=0;
        }
        rear++;
        arr[rear]=data;
    }
    public static void remove(){
        if(isEmpty()){
            System.out.println("queue is empty");
            return;
        }
        if(front==rear){
            front=-1;
            rear=-1;
        }else{
            front++;
        }
    }
    public static boolean isEmpty(){
        return front==-1;
    }
    public static int peek(){
        if(isEmpty()){
            System.out.println("queue is empty");
            return -1;
        }
        return arr[front];
    }
    public static int size(){
        int count=0;
        for(int i=front;i<=rear;i++){
            count++;
        }
        return count;
    }
    public static void display(){
        if(isEmpty()){
            System.out.println("queue is empty");
            return;
        }
        for(int i=front;i<=rear;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    }
    public static void main(String[] args){
        Queue q=new Queue(4);
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.display();
        q.remove();
        System.out.println(q.isEmpty());
        System.out.println(q.peek());
        System.out.println(q.size());
    }
}