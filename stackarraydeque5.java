import java.util.*;//second largest elentt
class Main{
    public static void main(String[] args){
    ArrayDeque<Integer> stack=new ArrayDeque<>();
    stack.push(10);
    stack.push(20);
    stack.push(1300);
    stack.push(2240);
    stack.push(5000);

    int largest=0;
    int seclargest=0;
    for(int x:stack){
        if(x>largest){
            seclargest=largest;
            largest=x;
        }else if(x>seclargest){
            seclargest=x;
        }
    }
    System.out.println("second largest element:"+seclargest);


    }
}