
public class CycleLinkedList {
        public static Node head;
    public static Node tail;
    public static int size;
    public static void main(String args[]){
        CycleLinkedList ll = new CycleLinkedList();
        ll.head = new Node(6);
        ll.head.next = new Node(2);
        ll.head.next.next = new Node(4);
        ll.head.next.next.next = new Node (3);
        ll.head.next.next.next.next = new Node (1);
        ll.head.next.next.next.next.next = ll.head.next.next.next;
        System.out.println(ll.cycledetect(ll.head));
        ll.removecycle(head);
        ll.printll();

        
    }

    public static void removecycle(Node head){

        Node slow = head;
        Node fast = head;
        boolean loop = false;

        while(fast != null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                loop =  true;
                break;
            }
        }
    
Node prev = null;
slow = head;
    if(loop){
        while(fast != slow){
            prev = fast;
            fast = fast.next;
            slow = slow.next;
        }
        prev.next = null;
    }
        else{
            System.out.println("Linked list dosen't have any Cycle or Loop");
        }
    }


    public static boolean cycledetect(Node head){

        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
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

    public Node(int data){
        this.data = data;
        this.next = null;
    }
}
}
