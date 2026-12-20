class Palindrome{
    public void num(long n,long digit,long reverse,int original){
        while(n>0){
        digit=n%10;
        reverse=reverse*10+digit;
        n=n/10;
    }
    System.out.println(reverse);
    if(reverse==original){
        System.out.println("palindrome");
    }else{
        System.out.println("not palindrome");
    }
}
}
class Main{
    public static void main(String[]args){
        Palindrome p=new Palindrome();
        p.num(1451,0,0,1451);
    }
}