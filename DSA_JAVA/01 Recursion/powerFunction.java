import java.util.Scanner;

public class powerFunction {
    public static int POW(int base,int expo){ // TC => O(log q)
        if(expo==0) return 1;
        int ans=POW(base, expo/2);
        if(expo%2==0) return ans*ans;
        return base*ans*ans;
    }
    public static int pow(int base,int expo){ // TC => O(q)
        if(expo==0){
            return 1;
        }
        if(expo==1){
            return base;
        }
        return base*pow(base, expo-1);
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int p=obj.nextInt();
        int q=obj.nextInt();
        System.out.println(p+"^"+q+" => "+POW(p,q));
        obj.close();
    }
}
