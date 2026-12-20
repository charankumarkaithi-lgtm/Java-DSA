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
    public static void display(){
        if(front==-1){
            System.out.println("queue is empty");
            return;
        }
        for(int i=front;i<=rear;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static boolean search(int value){    //Serching element
        for(int i=front;i<=rear;i++){
            if(arr[i]==value){
                return true;
        }
    }
        return false;
    }
    public static void evenodd(){     //Even or ODD element
        int c1=0;
        int c2=0;
        for(int i=front;i<=rear;i++){
            if(arr[i]%2==0){
                c1++;
            }else{
                c2++;
            }
        }
        System.out.println("even:"+c1);
        System.out.println("odd:"+c2);
    }
    public static int largest(){   ///Largest element
        int max=arr[front];
        for(int i=front;i<=rear;i++){
            if(arr[i]>=max){
                max=arr[i];
            }
        }
    return max;
    }
    public static int smallest(){  //Smallest element
        int min=arr[front];
        for(int i=front;i<=rear;i++){
            if(arr[i]<=min){
                min=arr[i];
            }
        }
    return min;
    }
    public static int sum(){   //Summ
        int sum=0;
        for(int i=front;i<=rear;i++){
            sum=sum+arr[i];
        }
        return sum;
}

    

}
    public static void main(String[] args){
        Queue q=new Queue(5);
        q.add(10);
        q.add(7);
        q.add(33);
        q.add(41);
        q.add(50);
        q.display();
        System.out.println(q.search(90));
        q.evenodd();
        System.out.println("Largest:"+q.largest());
        System.out.println("smallest:"+q.smallest());
        System.out.println("Sum:"+q.sum());
    }
}