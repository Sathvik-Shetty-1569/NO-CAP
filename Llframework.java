import java.util.LinkedList;
public class Llframework {
public static Node head;
public static Node tail;
    public class Node {
        int data;
        Node next;
    }




    public static void main(String args[]){

        LinkedList<Integer> ll = new LinkedList<>();
        ll.addFirst(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(8);
        ll.addLast(5);
        ll.addLast(7);
        ll.addLast(6);
        
        System.out.println(ll);

    }



   
}
