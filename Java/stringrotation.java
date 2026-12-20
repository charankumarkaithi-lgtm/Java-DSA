class Main{
    public static void main(String[] args){
        String s="abcdef";
        int k=2;
        k=k%s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=s.length()-k;i<s.length();i++){
            sb.append(s.charAt(i));
        }
        for(int i=0;i<s.length()-k;i++){
            sb.append(s.charAt(i));
        }
        System.out.println(sb);
    }
}