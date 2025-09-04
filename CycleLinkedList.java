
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
        ll.head = ll.mergesort(ll.head);
        ll.printll();

        
    }

    private static Node midfinder(Node head){
        Node slow = head;
        Node fast = head.next;

        while(fast != null&&fast.next!=null ){
            slow = slow.next;
            fast = fast.next.next;

        }

        return slow;
    }

     public static Node mergesort(Node head){
        if(head == null || head.next == null){
            return head;
        }
        Node mid = midfinder(head);
        Node rigNode = mid.next;
        mid.next = null;

        Node newleft = mergesort(head);
        Node newright = mergesort(rigNode);

        return merge(newleft,newright);
    }


    public static Node merge(Node head1, Node head2){
        Node mergell = new Node(-1);
        Node temp = mergell;

        while(head1 != null && head2 !=null){
            if(head1.data>=head2.data){
                
                temp.next = head2;
                temp = head2;
                head2 = head2.next;
            }
            else{
                temp.next = head1;
                temp = head1;
                head1 = head1.next;
            }
        }

        while(head1!=null){
            temp.next = head1;
            temp = head1;
            head1 = head1.next;
        }

        while(head2!=null){
            temp.next = head2;
            temp = head2;
            temp = head2.next;
        }

        

        return mergell.next;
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
