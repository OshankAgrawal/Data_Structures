import java.util.Scanner;

public class removeDuplicasyOfLL {
    public static void main(String[] args) {
        linkedlist ll=new linkedlist();
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        for(String s : inputArray){
            ll.append(Integer.parseInt(s));
        }
        Node temp=removeDuplacy(ll.head);
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        obj.close();
    }
    public static Node removeDuplacy(Node head){
        Node temp=head;
        Node temp1=head.next;
        while(temp1!=null){
            if(temp.data==temp1.data){
                temp.next=temp.next.next;
                temp1=temp1.next;
            }else{
                temp=temp.next;
                temp1=temp1.next;
            }
        }
        return head;
    }
}