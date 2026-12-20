class Main{
    public static void main(String[] args){
        String s="I am Learning java for dsa";
        String words[]=s.split(" ");
        String max=words[0];
        int count=words.length;
        for(int i=1;i<words.length;i++){
            if(words[i].length()>max.length()){
                max=words[i];
            }
        }
        System.out.println("words:"+count);
        System.out.println("Longest word:"+max);
    }
}