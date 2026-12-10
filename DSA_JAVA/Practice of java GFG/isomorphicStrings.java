import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class isomorphicStrings {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int t=obj.nextInt();
        obj.nextLine();
        while(t-->0){
            String s1=obj.nextLine();
            String s2=obj.nextLine();
            if(Solution.areIsomorphic(s1, s2)){
                System.out.println("Isomorphic.");
            }else{
                System.out.println("Not Isomorphic.");
            }
        }
    }
}
class Solution{
    public static boolean areIsomorphic(String s1,String s2){
        boolean flag=false;
        HashMap<Character,Integer> map1=new HashMap<>();
        HashMap<Character,Integer> map2=new HashMap<>();
        for(int i=0;i<s1.length();i++){
            if(map1.containsKey(s1.charAt(i))){
                map1.put(s1.charAt(i), map1.get(s1.charAt(i))+1);
            }else{
                map1.put(s1.charAt(i), 1);
            }
        }
        for(int i=0;i<s2.length();i++){
            if(map2.containsKey(s2.charAt(i))){
                map2.put(s2.charAt(i), map2.get(s2.charAt(i))+1);
            }else{
                map2.put(s2.charAt(i), 1);
            }
        }
        ArrayList<Integer> list1=new ArrayList<>();
        ArrayList<Integer> list2=new ArrayList<>();
        for(HashMap.Entry<Character,Integer> ele:map1.entrySet()){
            list1.add(ele.getValue());
        }
        for(HashMap.Entry<Character,Integer> ele:map2.entrySet()){
            list2.add(ele.getValue());
        }
        Collections.sort(list1);
        Collections.sort(list2);
        if(list1.equals(list2)){
            flag=true;
        }else{
            flag=false;
        }
        System.out.println(map1);
        System.out.println(map2);
        System.out.println(list1);
        System.out.println(list2);
        System.out.println(list1);
        System.out.println(list2);
        return flag;
    }
}