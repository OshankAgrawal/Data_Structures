class reverseLL{
    // Print the reverse list by creating a new list
    void printReverseList(Node head){
        linkedlist ll=new linkedlist();
        while(head!=null){
            ll.insertAtBeginning(head.data);
            head=head.next;
        }
        ll.display();
    }

    // Create the reverse list by creating a new list
    Node createReverseList(Node head){
        linkedlist ll=new linkedlist();
        while(head!=null){
            ll.insertAtBeginning(head.data);
            head=head.next;
        }
        return ll.head;
    }

    // Create the reverse list without creating a new list
    Node reverseList(Node head){
        if(head.next==null){
            return head;
        }else if(head.next.next==null){
            Node temp=head.next;
            head.next.next=head;
            head.next=null;
            return temp;
        }else{
            Node temp=head.next;
            Node temp1=head.next.next;
            head.next=null;
            while(temp1!=null){
                temp.next=head;
                head=temp;
                temp=temp1;
                temp1=temp1.next;
                temp.next=head;
            }
            return temp;
        }
    }
}
public class reverseLinkedList {
    public static void main(String[] args) {

        // Creation of Linked list
        linkedlist list=new linkedlist();
        list.append(100);
        list.append(200);
        list.append(300);
        list.append(400);
        list.append(500);
        list.append(600);
        System.out.println("Print Original List: ");
        list.display();


        // Print the reverse list by creating a new list
        System.out.println("\nPrint the reverse list by creating a new list: ");
        // Object creation of the reverse linked list class
        reverseLL rev=new reverseLL();
        rev.printReverseList(list.head);

        // Original List
        System.out.println("\nPrint Original List: ");
        list.display();

        // Create the reverse list by creating a new list
        Node temp=rev.createReverseList(list.head);
        System.out.println("\nCreate the reverse list by creating a new list: ");
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();

        // Original List
        System.out.println("\nTill now our original list is remain same.");
        System.out.println("\nPrint Original List: ");
        list.display();

        System.out.println("List head data: "+list.head.data);
        System.out.println("List tail data: "+list.tail.data);


        // Create the reverse list without creating a new list
        System.out.println("\nCreate the reverse list without creating a new list: ");
        System.out.println("Reverse List:");
        Node head=rev.reverseList(list.head);
        Node temp1=head;
        while(temp1!=null){
            System.out.print(temp1.data+" ");
            temp1=temp1.next;
        }
        System.out.println();

        System.out.println("\nReverse list head data: "+head.data);
        System.out.println("\nNow our original list is change.");
        System.out.println("\nPrint Original List: ");
        list.display();
    }
}
