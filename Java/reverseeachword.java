class Main{
    public static void main(String[] args){
        String s="i am learning java for dsa";
        String words[]=s.split(" ");
        for(int i=0;i<words.length;i++){
            StringBuilder sb=new StringBuilder(words[i]);
            sb.reverse();
        System.out.println(sb);
    }
}}