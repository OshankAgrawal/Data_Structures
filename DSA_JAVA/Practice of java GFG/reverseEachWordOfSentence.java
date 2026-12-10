import java.util.Scanner;

public class reverseEachWordOfSentence {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        System.out.println(Solution.reverseWords(str));
    }
}
class Solution {
    public static String reverseWords(String s) {
        StringBuilder sbs=new StringBuilder(s);
        for(int i=0;i<sbs.length()-1;i++){
            if(sbs.charAt(i)==' ' && sbs.charAt(i+1)==' '){
                sbs=sbs.deleteCharAt(i);
                i--;
            }
        }
        System.out.println(sbs);
        s=sbs.toString();
        StringBuilder sb=new StringBuilder();
        String arr[]=s.split(" ");
        for(int i=0;i<arr.length;i++){
            String str=arr[i];
            StringBuilder sbr=new StringBuilder(str);
            arr[i]=sbr.reverse().toString();
        }
        for(String str:arr){
            sb.append(str);
            sb.append(" ");
        }
        return sb.toString().trim();
    }
}
