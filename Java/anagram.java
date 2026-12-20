import java.util.*;
class Anagram{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        char a[]=s1.toCharArray();//earth
        char b[]=s2.toCharArray();//
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[j]<a[i]){
                    char temp=a[j];
                    a[j]=a[i];
                    a[i]=temp;
                }
            }}
            for(int i=0;i<a.length;i++){
                System.out.print(a[i]+" ");
            }
            System.out.println();
        for(int i=0;i<b.length;i++){
            for(int j=i+1;j<b.length;j++){
                if(b[j]<b[i]){
                    char temp=b[j];
                    b[j]=b[i];
                    b[i]=temp;
                }
            }}
            for(int i=0;i<b.length;i++){
                System.out.print(b[i]+" ");
            }
            System.out.println();
            int count=0;
            if(a.length != b.length){
                count++;
            }else{
                for(int i=0;i<a.length;i++){
                    if(a[i]!=b[i]){
                        count++;
                    }
                }
            }
            if(count==0){
                System.out.println("anagram");
            }else{
                System.out.println("not anagram");
            }
        }
    }
