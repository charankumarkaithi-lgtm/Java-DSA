import java.util.*;
class Main{
    public static void main(String[] args){
        ArrayDeque<Character> stack=new ArrayDeque<>();
        String str="charan";
        char ch[]=str.toCharArray();    //conversion of string to character array 
        System.out.println("character array:"+Arrays.toString(ch)); //printing character array
        for(char x:ch){
            stack.push(x);
        }
        for(int i=0;i<ch.length;i++){   //deleting from stack and inserting character array
            ch[i]=stack.pop();
        }
        System.out.println(Arrays.toString(ch));    //reversed character array
        String st=new String(ch);
        System.out.println("reversed String:"+" "+st);  //reversed string
    }
}