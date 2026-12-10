import java.util.HashMap;
import java.util.Scanner;

public class repeatingCharacter {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        System.out.println(Solution.findRepeating(str));
        obj.close();
    }
}
class Solution{
    public static char findRepeating(String s){
        char ch='#';
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                map.put(s.charAt(i), map.get(s.charAt(i))+1);
            }else{
                map.put(s.charAt(i), 1);
            }
        }
        for(int i=0;i<s.length();i++){
            if(map.get(s.charAt(i))>1){
                ch=s.charAt(i);
                break;
            }
        }
        return ch;
    }
}