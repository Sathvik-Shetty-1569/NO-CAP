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
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] ==null){
                return false;
            }
            curr = curr.children[idx];
        }
        return true;

    }
    public static void main(String args[]){
        String word []= {"the", "there", "thee", "a", "any"};
        for(int i = 0;i<word.length;i++){
            insert(word[i]);
        }
        System.out.print(search("theri"));
    }
}
