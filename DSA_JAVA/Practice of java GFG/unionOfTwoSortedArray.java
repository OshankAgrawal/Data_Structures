import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class unionOfTwoSortedArray {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str1=obj.nextLine();
        String strArray1[]=str1.split(",");
        int nums1[]=new int[strArray1.length];
        for(int i=0;i<strArray1.length;i++){
            nums1[i]=Integer.parseInt(strArray1[i]);
        }
        String str2=obj.nextLine();
        String strArray2[]=str2.split(",");
        int nums2[]=new int[strArray2.length];
        for(int i=0;i<strArray2.length;i++){
            nums2[i]=Integer.parseInt(strArray2[i]);
        }
        obj.close();
        System.out.println(SolutionUnion.sortedArray1(nums1, nums2));
        System.out.println(SolutionUnion.sortedArray2(nums1, nums2));
        System.out.println(SolutionUnion.sortedArray3(nums1, nums2));
        System.out.println(SolutionUnion.sortedArray4(nums1, nums2));
    }
}
class SolutionUnion{
    public static List<Integer> sortedArray1(int nums1[],int nums2[]){
        HashMap<Integer,Integer> map=new HashMap<>();
        List<Integer> list=new ArrayList<>();
        for(int num:nums1) map.put(num,map.getOrDefault(num,0)+1);
        for(int num:nums2) map.put(num,map.getOrDefault(num,0)+1);
        for(int num:map.keySet()) list.add(num);
        return list;
    }
    public static List<Integer> sortedArray2(int nums1[],int nums2[]){
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums1) set.add(num);
        for(int num:nums2) set.add(num);
        List<Integer> list=new ArrayList<>(set);
        return list;
    }
    public static List<Integer> sortedArray3(int nums1[],int nums2[]){
        // This solution is noy give the right answer because the answer should be in sorted order.
        List<Integer> list=new ArrayList<>();
        for(int num:nums1){
            if(!(list.contains(num))) list.add(num);
        }
        for(int num:nums2){
            if(!(list.contains(num))) list.add(num);
        }
        return list;
    }
    public static List<Integer> sortedArray4(int nums1[],int nums2[]){
        int i=0,j=0,n=nums1.length,m=nums2.length;
        List<Integer> list=new ArrayList<>();
        while(i<n && j<m){
            if(nums1[i]<=nums2[j]){
                if(list.size()==0 || list.get(list.size()-1)!=nums1[i]){
                    list.add(nums1[i]);
                }
                i++;
            }else{
                if(list.size()==0 || list.get(list.size()-1)!=nums2[j]){
                    list.add(nums2[j]);
                }
                j++;
            }
        }
        while(i<n){
            if(list.get(list.size()-1)!=nums1[i]){
                list.add(nums1[i]);
            }
            i++;
        }
        while(j<m){
            if(list.get(list.size()-1)!=nums2[j]){
                list.add(nums2[j]);
            }
            j++;
        }
        return list;
    }
}