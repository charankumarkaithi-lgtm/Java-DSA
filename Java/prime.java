class Primenumber{
    public void prime(int n){
        if(n<=1){
            System.out.println("not prime");
            return;
        }else{
            for(int i=2;i<n;i++){
                if(n%i==0){
                    System.out.println("not prime");
                    return;
                }
            }
        }
        System.out.println("prime num");
    }
}
class Main{
    public static void main(String[] args){
        Primenumber pm=new Primenumber();
        pm.prime(16);
    }
}