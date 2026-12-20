class Main{
    public static void main(String[] args){
        String words[]={"i","am","learning","java"};
        for(int i=0;i<words.length;i++){
            StringBuilder sb=new StringBuilder(words[i]+" ");
            System.out.print(sb);
        }
    }
}