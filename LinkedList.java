public class LinkedList {
    public static Node head;
    public static Node tail;
    public static int size;

    public static void main(String args[]){
        LinkedList ll = new LinkedList();
        ll.Addnodestart(2);
        ll.Addnodestart(5);
        ll.Addnodestart(7);
        ll.Addnodelast(8);
        ll.printll();
        ll.addinmiddle(1,7);
        ll.printll();
        System.out.println(ll.size);
        // ll.removefirst();
        ll.printll();
        // ll.removelast();
        ll.printll();
        // System.out.println(ll.size);
        // System.out.println(search(4));
        // System.out.println(searchrecurssion(size, size, ll.head));
        // ll.reverselist();
        // ll.printll();
        // System.out.println(ll.palindromecheck(ll.head));

        // LinkedList l2 = new LinkedList();
        // l2.Addnodelast(1);
        // l2.Addnodelast(2);
        // l2.head.next.next = ll.head.next.next.next;
        
        // System.out.println(Intersectioncheck(ll.head, l2.head));

        ll.DeleteNafterM(2, 2, ll.head);
        ll.printll();
        
    }

    public static void DeleteNafterM(int n, int m,Node head){

        Node temp = head;
        int remove = n;
        int retain = m;
        while(temp!= null){
            
            while(retain!=1&&temp!=null){
                temp = temp.next;
                retain--;
            }

            if(retain == 1 ){
                Node temp2 = temp;
                while (remove!=0 && temp2.next!=null) {
                    temp2 = temp2.next;
                    remove--;
                }
                if(temp2.next == null){
                    return;
                }
               
                temp.next = temp2.next;
            }

            retain = m;
            remove = n;


       
        


        }

    }



    public static boolean Intersectioncheck(Node head1 , Node head2){
        Node temp = head1;
        while(temp!=null){
            Node temp2 = head2;
            while (temp2!= null) {
                if(temp == temp2){
                    return true;
                }
                temp2 = temp2.next;
            }
            temp = temp.next;
        }
        return false;
    }

    public static boolean palindromecheck(Node head){
        if(head == null || head.next == null){
            return true;
        }
        Node prev = null;
        Node curr = midfinder(head);
        
        while(curr!=null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node r = prev;
        Node l = head;
        while(r!=null){
            if(l.data != r.data){
                return false;
            }
            l = l.next;
            r = r.next;
            
        }

        return true;

        
    }

   public static Node midfinder(Node head) {
    Node slow = head;
    Node fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;
}


    public static void reverselist(){
        if(head == null){
            System.out.println("Empty Linked List");
            return;
        }
        Node temp = null;
        Node newnode = head;
        tail = head;
        while(newnode != null){
            Node next = newnode.next;
           newnode.next = temp;
           temp = newnode;
           newnode = next;
        }
        head = temp;


    }

    public static int searchrecurssion(int key,int i,Node temp){

        if(temp == null){
            return -1;
        }
        if(temp.data == key){
            return i;
        }
         return searchrecurssion(key,i+1,temp.next);
        
    }

    public static int search(int key){
        Node temp = head;
        int count = 0;

        while(temp != null){
            if(temp.data == key){
                return count;
            }
            temp = temp.next;
            count++;
        }
        return -1;
    }

    public static void removefirst(){
        if(size==0){
            System.out.println("The Linked List is empty");
            return;
        }
        if(size == 1){
            head = null;
            tail = null;
            size--;
        }
        head = head.next;
        size--;

    }

    public static void removelast(){
        if(size==0){
            System.out.println("The Linked List is empty");
            return;
        }
         if(size == 1){
            head = null;
            tail = null;
            size--;
        }
        Node temp = head;
        while(temp.next != tail){
            temp = temp.next;
        }
        tail = temp;
        tail.next = null;
        size--;
    }

    public static void addinmiddle(int idx, int data){

        Node temp = head;

        if(idx == 0){
            Node temp2 = new Node(data);
            temp2.next = head;
            head = temp2;
            size++;
            return;
        }


        while(idx >1){
            temp = temp.next;
            idx--;
        }
        Node temp2  = new Node(data); 
        temp2.next = temp.next;
        temp.next = temp2; 
        size++;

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


    public static void Addnodestart(int data){
        Node newNode = new Node(data);

        if(head == null){
           head = tail = newNode;
           size++;
            return;
        }
       newNode.next = head;
        head = newNode;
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


