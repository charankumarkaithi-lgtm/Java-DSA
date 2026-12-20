class Main{
    public static void main(String[] args){
        String str="Charan";
        StringBuilder sb=new StringBuilder(str);
        sb.append(" kumar");
        sb.insert(4,"it");
        sb.deleteCharAt(6);
        sb.reverse();
        sb.setCharAt(4,'d');
        sb.reverse();
       // sb.toString();
        sb.insert(8,"k");
        sb.deleteCharAt(9);

        System.out.println(sb);
    }
}