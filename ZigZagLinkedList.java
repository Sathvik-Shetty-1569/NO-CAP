import org.w3c.dom.Node;

public class ZigZagLinkedList {
     public static Node head;
    public static Node tail;
    public static int size;
    public static void main(String args[]){
        ZigZagLinkedList ll = new ZigZagLinkedList();
        ll.head = new Node(1);
        ll.head.next = new Node(2);
        ll.head.next.next = new Node(3);
        ll.head.next.next.next = new Node (4);
        ll.head.next.next.next.next = new Node (5);
        ll.zigzag(head);
        ll.printll();
        Node tail = ll.doubly(head);
        ll.printprev(tail);

    }

    public void printprev(Node head){
         if(head == null){
            System.out.println("Linkedlist is Empty");
        }
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data);
            temp = temp.prev;
            System.out.print(" --> ");
        }
        System.out.println("null");
    }

    public static Node doubly(Node head){
        Node curr = head.next;
        Node previ = head;
        while(curr!=null){
            curr.prev = previ;
            previ = curr;
            curr = curr.next;
        }
        return previ;

    }

    public static void zigzag(Node head){
        Node slow = head;
        Node fast = head.next;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }
        Node prev= slow;
        Node curr = slow.next;
        slow.next = null;

        while(curr!=null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node last = prev;
        Node first = head;

        while(last!=null){
            Node temp1 = first.next;
            Node temp2 = last.next;
            first.next = last;
            last.next = temp1;
            first = temp1;
            last = temp2;
        }
        
    }

          public static void printll(){
       
        if(head == null){
            System.out.println("Linkedlist is Empty");
        }
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data);
            temp = temp.next;
            System.out.print(" --> ");
        }
        System.out.println("null");
    }


    public static void Addnodelast(int data){
         Node newNode = new Node(data);

        if(head == null){
           head = tail = newNode;
           size++;
            return;
        }
       tail.next = newNode;
        tail = newNode;
        size++;
    }

    public static class Node{
    int data;
    Node next;
    Node prev;

    public Node(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
}
