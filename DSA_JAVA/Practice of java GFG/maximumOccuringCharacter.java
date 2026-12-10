import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class maximumOccuringCharacter {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        System.out.println(Solution.answer(str));
        obj.close();
    }
}
class Solution{
    public static char answer(String s){
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch)+1);
            }else{
                map.put(ch, 1);
            }
        }
        int max=0;
        for(HashMap.Entry<Character,Integer> ele:map.entrySet()){
            if(ele.getValue()>max){
                max=ele.getValue();
            }
        }
        ArrayList<Character> list=new ArrayList<>();
        for(HashMap.Entry<Character,Integer> ele:map.entrySet()){
            if(ele.getValue()==max){
                list.add(ele.getKey());
            }
        }
        Collections.sort(list);
        char ans=list.get(0);
        return ans;
    }
}