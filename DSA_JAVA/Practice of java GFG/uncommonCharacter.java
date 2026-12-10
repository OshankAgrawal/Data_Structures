import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Scanner;

public class uncommonCharacter {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str1=obj.nextLine();
        String srt2=obj.nextLine();
        String ans=Solution.uncommonChar(str1, srt2);
        System.out.println(ans);
        System.out.println((Solution2.uncommonChar(str1, srt2)));
        obj.close();
    }
}
class Solution{
    // Time Complexity of this solution "O(n⋅m+(n+m)log(n+m))"
    // Space Complexity of this solution "O(m+n)"
    // One more problem in this code is 
    // It does not remove the repeating elements
    // Example: - For Input: - "characters" , "alphabets"
    // output:- "bcclprr"
    // Correct Output: - "bclpr"
    public static String uncommonChar(String str1,String str2){
        ArrayList<Character> list1=new ArrayList<>();
        ArrayList<Character> list2=new ArrayList<>();
        for(int i=0;i<str1.length();i++){
            list1.add(str1.charAt(i));
        }
        for(int i=0;i<str2.length();i++){
            list2.add(str2.charAt(i));
        }
        ArrayList<Character> list3=new ArrayList<>(list1);
        list1.removeAll(list2);
        list2.removeAll(list3);
        ArrayList<Character> list4=new ArrayList<>(list1);
        for(char ch : list2){
            list4.add(ch);
        }
        Collections.sort(list4);
        StringBuilder str=new StringBuilder();
        for(char ch : list4){
            str.append(ch);
        }
        if(str.isEmpty()){
            str.append("-1");
        }
        return str.toString();
    }
}
class Solution2{
    public static String uncommonChar(String str1,String str2){
        HashSet<Character> set1=new HashSet<>();
        HashSet<Character> set2=new HashSet<>();
        for(char ch : str1.toCharArray()){
            set1.add(ch);
        }
        for(char ch : str2.toCharArray()){
            set2.add(ch);
        }
        HashSet<Character> set3=new HashSet<>(set1);
        set1.removeAll(set2);
        set2.removeAll(set3);
        ArrayList<Character> result=new ArrayList<>(set1);
        for(char ch : set2){
            result.add(ch);
        }
        Collections.sort(result);
        StringBuilder str=new StringBuilder();
        for(char ch : result){
            str.append(ch);
        }
        if(str.isEmpty()){
            str.append("-1");
        }
        return str.toString();
    }
}