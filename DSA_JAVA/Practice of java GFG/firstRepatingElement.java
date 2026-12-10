import java.util.*;
public class firstRepatingElement {
    // Return the index of first repeating element
    // 1 based indexing is used
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int array[]=new int[size];
        for(int i=0;i<size;i++){
            array[i]=obj.nextInt();
        }
        Solution sc=new Solution();
        System.out.println(sc.repeatElement(array));
        obj.close();
    }
}
class Solution{
    int repeatElement(int arr[]){
        int ren=-1;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            } else{
                map.put(arr[i],1);
            }
        }
        ArrayList<Integer> array=new ArrayList<>();
        for(HashMap.Entry<Integer,Integer> ele : map.entrySet()){
            if(ele.getValue()>1){
                array.add(ele.getKey());
            }
        }
        for(int i=0;i<arr.length;i++){
            if(array.contains(arr[i])){
                ren=i+1;
                break;
            }
        }
        return ren;
    }
}