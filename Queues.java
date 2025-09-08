import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;
public class Queues {
    public static void main(String args[]){
        String str = "aabccxb";
        firstnonrepeating(str);

        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q.add(9);
        q.add(10);
        // Interleaving(q);
        ReverseQueue(q);
        printbinary(6);
        
        int arr[]  = {4,6,2,3};
        minlength(arr, arr.length);

    }

    public static void minlength(int arr[], int n){
        PriorityQueue <Integer> pq = new PriorityQueue<>();

        for(int i = 0;i<n;i++){
            pq.add(arr[i]);
        }
        int res=0;
        while(pq.size()>1){
            int a = pq.poll();
            int b = pq.poll();
            res = res + a+b;
            pq.add(a+b);
        }
        System.out.println("The Minimum cost is "+res);


    }

    public static void printbinary(int n){
        Queue <String> q = new LinkedList<>();
        q.add("1");

        while(n!= 0){
            String s1 = q.remove();
            System.out.print(s1+" ");
            q.add(s1 +"0");
            q.add(s1+"1");
            n--; 
        }
System.out.println();



    }

    public static void Interleaving(Queue<Integer>q1){
        int mid = q1.size()/2;
        Queue<Integer> q2 = new LinkedList<>(); 
        while(mid != 0){
            mid--;
            q2.add(q1.remove());
        }
        while(!q2.isEmpty()){
            q1.add(q2.remove());
            q1.add(q1.remove());
        }
        while(!q1.isEmpty()){
            System.out.print(q1.remove()+" ");
        }System.out.println();
    }


    public static void ReverseQueue(Queue<Integer>q1){
        Stack <Integer> s = new Stack();
        while(!q1.isEmpty()){
            s.push(q1.remove());
        }

        while(!s.isEmpty()){
            q1.add(s.pop());
        }

        while(!q1.isEmpty()){
            System.out.print(q1.remove()+" ");
        }System.out.println();
    }

    public static void firstnonrepeating(String str){
        Queue<Character> q1 = new LinkedList<>();
        int freq[] = new int[26];
        for(int i = 0;i<str.length();i++){
            char c = str.charAt(i);
            freq[c-'a']++;
            q1.add(c);
            while(!q1.isEmpty() && freq[q1.peek()-'a'] != 1){
                q1.remove();
            }
    }
    if(q1.isEmpty()){
        System.out.println("No Non-Repeating elements found");
        return;
    }
    System.out.println("The First Non-Repeating element is "+q1.peek());

}
}
