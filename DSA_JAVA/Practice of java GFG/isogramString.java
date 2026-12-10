import java.util.HashMap;
import java.util.Scanner;
public class isogramString {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String s=obj.nextLine();
        if(Solution.isIsogram(s)){
            System.out.println("String is isogram.");
        }else{
            System.out.println("String is not isogram.");
        }
        obj.close();
    }
}
class Solution{
    public static boolean isIsogram(String str){
        boolean flag=true;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch)+1);
            }else{
                map.put(ch, 1);
            }
        }
        for(HashMap.Entry<Character,Integer> ele:map.entrySet()){
            if(ele.getValue()>1){
                flag=false;
                break;
            }
        }
        return flag;
    }
}