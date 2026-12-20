class Main{
    public static void main(String[] args){
        String s="banana";
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            boolean value=false;
            for(int k=0;k<i;k++){
                char b=s.charAt(k);
                if(b == a){
                    value = true;
                    break;
                }
            }
            if(value){
                continue;
            }
            int count=1;
            for(int j=i+1;j<s.length();j++){
                char c=s.charAt(j);
                if(c==a){
                    count++;
                }
            }
            if(count>1){
                System.out.println("Duplicate values:"+a+" - "+count);
            }
        }
    }
}