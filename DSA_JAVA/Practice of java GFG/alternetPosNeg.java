import java.util.Scanner;
public class alternetPosNeg {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int array[]=new int[size];
        for(int i=0;i<size;i++){
            array[i]=obj.nextInt();
        }
        int pos[]=new int[size/2];
        int neg[]=new int[size/2];
        for(int i=0;i<pos.length;i++){
            for(int j=0;j<size;j++){
                if(array[j]>=0){
                    pos[i]=array[j];
                    i++;
                }
            }
        }
        for(int i=0;i<neg.length;i++){
            for(int j=0;j<size;j++){
                if(array[j]<0){
                    System.out.println(i+" "+j);
                    neg[i]=array[j];
                    i++;
                }
            }
        }
        System.out.println("Postive array");
        for(int i=0;i<pos.length;i++){
            System.out.print(pos[i]+" ");
        }
        System.out.println("Negative array");
        for(int i=0;i<neg.length;i++){
            System.out.print(neg[i]+" ");
        }
        for(int i=0;i<size;i++){
            if(i%2==0){
                array[i]=pos[i/2];
            } else{
                array[i]=neg[i/2];
            }
        }
        System.out.println("Output array");
        for(int i=0;i<size;i++){
            System.out.print(array[i]+" ");
        }
        obj.close();
    }
}
