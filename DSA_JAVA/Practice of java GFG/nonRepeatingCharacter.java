import java.util.HashMap;
import java.util.Scanner;

public class nonRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.println(Solution.nonRepetingChar(str));
        sc.close();
    }
}
class Solution{
    public static char nonRepetingChar(String s){
        char ans='$';
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch)+1);
            }else{
                map.put(ch, 1);
            }
        }
        for(int i=0;i<s.length();i++){
            char cha=s.charAt(i);
            if(map.get(cha)==1){
                ans=cha;
                break;
            }
        }
        return ans;
    }

    public static char[] isValid(int num) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isValid'");
    }
}