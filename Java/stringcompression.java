class Main{
    public static void main(String[] args){
        String s="aaabbbbccc";
        int count=1;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i+1<s.length() && s.charAt(i) == s.charAt(i+1)){
                count++;
            }else{
                sb.append(s.charAt(i));
                sb.append(count);
                count=1;
            }
        }
        System.out.println(sb);
    }
}