import java.util.*;
public class countCharacters {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        int n=obj.nextInt();
        int ans=Solution.getCount(str, n);
        System.out.println(ans);
    }
}
class Solution{
    public static int getCount(String s,int n){
        StringBuilder str=new StringBuilder(s);
        for(int i=0;i<str.length()-1;i++){
            if(str.charAt(i)==str.charAt(i+1)){
                str.delete(i,i+1);
            }
        }
        System.out.println(str.length());
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch)+1);
            }else{
                map.put(ch, 1);
            }
        }
        System.out.println(map);
        
        int count=0;
        for(HashMap.Entry<Character,Integer> ele:map.entrySet()){
            if(ele.getValue()==n){
                count++;
            }
        }
        System.out.println(n);
        return count;
    }
}