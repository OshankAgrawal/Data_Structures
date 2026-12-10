import java.util.ArrayList;
import java.util.Scanner;

public class binaryString {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        System.out.println(Solution.count(str));
        System.out.println(Solution2.count(str));
        System.out.println(Solution3.count(str));
        obj.close();
    }
}
class Solution{
    // Exceed space complexity
    public static int count(String s){
        ArrayList<String> set=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            for(int j=i+2;j<=s.length();j++){
                String st=s.substring(i,j);
                if(st.charAt(0)=='1' && st.charAt(st.length()-1)=='1'){
                    set.add(st);
                }
            }
        }
        return set.size();
    }
}
class Solution2{
    // Exceed time complexity
        public static int count(String s){
        int count=0;
        for(int i=0;i<s.length();i++){
            for(int j=i+2;j<=s.length();j++){
                String st=s.substring(i,j);
                if(st.charAt(0)=='1' && st.charAt(st.length()-1)=='1'){
                    count++;
                }
            }
        }
        return count;
    }
}
class Solution3{
    public static int count(String s){
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                count++;
            }
        }
        return (count*(count-1))/2;
    }
}