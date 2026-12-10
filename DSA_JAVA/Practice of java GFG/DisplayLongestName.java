import java.util.ArrayList;
import java.util.Scanner;

public class DisplayLongestName {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        ArrayList<String> list=new ArrayList<>();
        for(String s : inputArray){
            list.add(s);
        }
        System.out.println(Solution.longest(list));
        obj.close();
    }
}
class Solution{
    public static String longest(ArrayList<String> list){
        int max=0;
        String ans="";
        for(String s : list){
            if(max<=s.length()){
                max=s.length();
            }
        }
        for(String s : list){
            if(max==s.length()){
                ans=s;
            }
        }
        return ans;
    }
}