public class practiceLL {
    public static void main(String[] args) {
        linkedlist ll=new linkedlist();
        ll.append(2);
        ll.append(11);
        ll.append(6);
        ll.append(8);
        ll.display();
        ll.rotate(6);
        ll.display();
        System.out.println("Second");
        linkedlist l=new linkedlist();
        for(int i=1;i<=6;i++){
            l.append(i);
        }
        l.display();
        l.rotate(2);
        l.display();
    }
}
