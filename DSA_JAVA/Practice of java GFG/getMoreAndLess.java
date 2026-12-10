import java.util.Scanner;

class getMoreAndLess{
    public static void main(String args[]){
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=obj.nextInt();
        }
        int x=obj.nextInt();
        int ans[]=new int[2];
        Solution sc=new Solution();
        ans=sc.answer(arr,x);
        for(int i=0;i<2;i++){
            System.out.print(ans[i]+" ");
        }
        obj.close();
    }
}

class Solution {
    int[] answer(int[] arr, int x) {
        // code here
        System.out.println("Class successfully called");
        int array[]=new int[2];
        int countless=0,countequal=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<x){
                countless++;
                continue;
            } else if(arr[i]==x){
                countequal++;
                continue;
            } else{
                break;
            }
        }
        array[0]=countless+countequal;
        array[1]=arr.length-countless;
        return array;
    }
}