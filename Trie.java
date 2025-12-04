public class Trie {

    static class Node{
        Node children[] = new Node[26];
        boolean eow;
        
        Node(){
            for(int i = 0;i<children.length;i++){
                children[i] = null;
            }
        }
    }

    static Node root = new Node();

    public static void insert(String word){ //O[L]
        Node curr = root;
        for(int i = 0;i<word.length();i++){
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null){

                Node newnode = new Node();
                curr.children[idx] = newnode;
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public static boolean search(String word){
        Node curr = root;
        for(int i = 0;i<word.length();i++){
            char c = Character.toLowerCase( word.charAt(i));
            int idx = c - 'a';
            if(curr.children[idx] ==null){
                return false;
            }
            curr = curr.children[idx];
        }
        return curr.eow==true;

    }

    public static boolean wordbreakproblem (String word){
        Node curr = root;
        for(int i = 0;i<word.length();i++){
            
            char c = word.charAt(i);
            int idx = c-'a';
            if(curr.children[idx] == null){
                return false;
            }
            
            curr = curr.children[idx]; 
            if(curr.eow == true){
                curr = root;
            }
        }
        return true;
    }
    public static void main(String args[]){
        String word []= {"the", "there", "thee", "a", "any"};
        String words[] = {"i","like","samsung","mobile"};
        for(int i = 0;i<words.length;i++){
            insert(words[i]);
        }
        System.out.println(search("Ther"));

        System.out.println(wordbreakproblem("ilikesamsung"));
    }
}
