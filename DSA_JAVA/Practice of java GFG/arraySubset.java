import java.util.*;
public class arraySubset {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size1=obj.nextInt();
        int size2=obj.nextInt();
        int arr1[]=new int[size1];
        int arr2[]=new int[size2];
        for(int i=0;i<size1;i++){
            arr1[i]=obj.nextInt();
        }
        for(int i=0;i<size2;i++){
            arr2[i]=obj.nextInt();
        }
        Solution sc=new Solution();
        String string=sc.isSubset(arr1, arr2, size1, size2);
        System.out.println(string);
        obj.close();
    }
}
class Solution{
    public String isSubset( int a1[], int a2[], int n, int m) {
        Arrays.sort(a1);
        Arrays.sort(a2);
        if(a1.length<a2.length){
            return "No";
        }
        String str="Yes";
        int p=0;
        for(int i=0;i<a1.length;i++){
            str="Yes";
            for(int j=p;j<a2.length;j++){
                if(a1[i]==a2[j]){
                    p=j+1;
                    i++;
                    continue;
                } else{
                    str="No";
                    break;
                }
            }
            // if(str=="No"){
            //     break;
            // }
        }
        return str;
    }
}