import java.util.Scanner;

public class evenOddRearrangement {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int array[]=new int[size];
        for(int i=0;i<size;i++){
            array[i]=obj.nextInt();
        }
        Solution1 sc=new Solution1();
        sc.answer(array, size);
        System.out.println();
        Solution2 sc2=new Solution2();
        sc2.answer(array,size);
        obj.close();
    }
}
class Solution1{
    // Condition is that Odd Numbers and Even Numbers are equal
    // only in that condition it is applicable
    void answer(int[] arr,int n){
        int oddArray[]=new int[n/2];
        int evenArray[]=new int[n/2];
        int evenCount=0,oddCount=0;
        for(int num : arr){
            if(num%2==0){
                evenArray[evenCount++]=num;
            }else{
                oddArray[oddCount++]=num;
            }
        }
        int evenIdx=0,oddIdx=0,i=0;
        while(evenIdx < evenCount && oddIdx < oddCount){
            arr[i++]=evenArray[evenIdx++];
            arr[i++]=oddArray[oddIdx++];
        }
        for(int k=0;k<n;k++){
            System.out.print(arr[k]+" ");
        }
    }
}
class Solution2{
    void answer(int arr[],int n){
        int i=0,j=1;
        while(i < n && j < n){
            while(i < n && arr[i]%2==0){
                i +=2;
            }
            while(j < n && arr[j]%2!=0){
                j +=2;
            }
            if(i < n && j < n){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        for(int k=0;k<n;k++){
            System.out.print(arr[k]+" ");
        }
    }
}