import java.util.*;
public class duplicateElements {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int array[]=new int[size];
        for(int i=0;i<size;i++){
            array[i]=obj.nextInt();
        }
        Solution sc=new Solution();
        System.out.println(sc.duplicate(array));
        obj.close();
    }
}
class Solution{
    ArrayList<Integer> duplicate(int[] array){
        Arrays.sort(array);
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num : array){
            if(map.containsKey(num)){
                map.put(num, map.get(num)+1);
            }else{
                map.put(num, 1);
            }
        }
        ArrayList<Integer> list=new ArrayList<>();
        for(HashMap.Entry<Integer,Integer> ele : map.entrySet()){
            if(ele.getValue()>1){
                list.add(ele.getKey());
            }
        }
        if(list.isEmpty()){
            list.add(-1);
        }
        Collections.sort(list);
        return list;
    }
}