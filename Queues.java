import java.util.LinkedList;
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
