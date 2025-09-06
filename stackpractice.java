import java.util.Arrays;
import java.util.LinkedList;
import java.util.Stack;
public class stackpractice {

    public static class Node {
        char data;
        Node next;

        Node(char data){
            this.data = data;
            this.next = null;
        }
    }


    public static void main(String args[]){
    LinkedList<Character> ll = new LinkedList<>();
    Node a = new Node('a');
    Node b = new Node('b');
    Node c = new Node('c');
    Node d = new Node('b');
    Node e = new Node('a');

    a.next = b;
    b.next = c;
    c.next = d;
    d.next = e;
    e.next = null;
    palindromecheck(a);

    int [] height = {7,0,4,2,5,0,6,4,0,5};
    trappingrainwater(height);

    }

    public static void trappingrainwater(int arr[]){
    Stack<Integer> s = new Stack<>();
        int l[] = new int[arr.length];
        int r[] = new int[arr.length];
        
        for(int i = arr.length-1;i>=0;i--){
            if(s.isEmpty()){
                r[i] = arr[i];
                s.push(arr[i]);
            }
            else{
                if(arr[i] > s.peek()){
                    r[i] = arr[i];
                    s.push(r[i]);
                }
                else{
                    r[i] = s.peek();
                }
            }
            ;
        }
                System.out.println(Arrays.toString(r));

    Stack<Integer> sl = new Stack<>();

         for(int i = 0;i<arr.length;i++){
            if(sl.isEmpty()){
                l[i] = arr[i];
                sl.push(arr[i]);
            }
            else{
                if(arr[i] > sl.peek()){
                    l[i] = arr[i];
                    sl.push(l[i]);
                }
                else{
                    l[i] = sl.peek();
                }
            }
            ;
        }
        System.out.println(Arrays.toString(l));
        int trappedwater[] = new int[arr.length];
        for(int i = 0;i<arr.length;i++){
            trappedwater[i] = Math.min(r[i], l[i]) - arr[i];
        }
        System.out.println(Arrays.toString(trappedwater));

    }

    public static void palindromecheck(Node head){

        Node slow = head;
        Node fast = head.next;
        Stack<Character> s = new Stack<>();
        s.push(slow.data);


        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            s.push(slow.data);

        }

        if(fast == null){
            s.pop();
            slow = slow.next;
        }
        
        while(!s.isEmpty()){
            if(slow.data!=s.peek()){
                System.out.println("Not a Palindrome");
                return;
            }
            s.pop();
            slow = slow.next;
        }

        System.out.println("It is a Palindrome");





    }



}
