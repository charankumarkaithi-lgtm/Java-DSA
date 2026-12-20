class Main{
    public static void main(String[] args){
        String s="banana";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int count=1;
            for(int j=i+1;j<s.length();j++){
                char rh=s.charAt(j);
                if(ch == rh){
                    count++;
                }
            }
            if(count==1){
                System.out.print(ch+" ");
            }
        }
    }
}