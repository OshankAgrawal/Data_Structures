import java.util.Scanner;

public class javaClasses {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int t=obj.nextInt();
        while(t-- > 0){
            int l,w,h;
            l=obj.nextInt();
            w=obj.nextInt();
            h=obj.nextInt();
            Solution sc=new Solution();
            sc.setLength(l);
            sc.setHeight(h);
            sc.setWidth(w);
            sc.volume();
            obj.close();
        }
    }
}
class Solution{
    int length,height,width;
    public void setLength(int l){
        length=l;
    }
    public void setWidth(int w){
        width=w;
    }
    public void setHeight(int h){
        height=h;
    }
    public void volume(){
        int volume=length*width*height;
        System.out.println(volume);
    }
}