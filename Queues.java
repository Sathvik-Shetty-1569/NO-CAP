import java.util.LinkedList;
import java.util.Queue;
public class Queues {
    public static void main(String args[]){
        String str = "aabccxb";
        firstnonrepeating(str);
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

    System.out.println("The First Non-Repeating element is "+q1.peek());

}
}
