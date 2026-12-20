class Main{
    public static void main(String[] args){
        String s="banana";
        char freq[]=s.toCharArray();
        int visited=-1;
        for(int i=0;i<s.length();i++){
            if(freq[i]==(char)visited){
                continue;
            }
            int count=1;
            for(int j=i+1;j<s.length();j++){
                if(freq[i]==freq[j]){
                    count++;
                    freq[j]=(char)visited;
                }
            }
            System.out.println(freq[i]+" | "+count);
            
        }
    }
}