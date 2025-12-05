public class Trie {

    static class Node{
        Node children[] = new Node[26];
        boolean eow;
        int freq;
        
        Node(){
            for(int i = 0;i<children.length;i++){
                children[i] = null;
            }
            freq = 1;
            eow = false;
        }
    }

    static Node root = new Node();

    public static void insert(String word){ //O[L]
        Node curr = root;
        for(int i = 0;i<word.length();i++){
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null){

                curr.children[idx] =  new Node();
            }
            else{
                curr.children[idx].freq ++;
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

    public static boolean startwith(String word){
        Node curr = root;
        for(int i = 0;i<word.length();i++){
            char c = Character.toLowerCase( word.charAt(i));
            int idx = c - 'a';
            if(curr.children[idx] ==null){
                return false;
            }
            curr = curr.children[idx];
        }
        return true;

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

    public static void prefixword(Node root, String ans){
        if(root == null){
            return;
        }
        if(root.freq==1){
            System.out.println(ans);
            return;
        }
        for(int i = 0;i<root.children.length;i++){
            if(root.children[i] !=null){
                prefixword(root.children[i], ans+(char)(i+'a'));
            }
        }
    }

    public static int countnodes(Node root){
        if(root == null){
            return 0;
        }
        int count = 0;
        for(int i = 0;i<root.children.length;i++){
            if(root.children[i] != null){
                count += countnodes(root.children[i]);
            }
        }
        return count + 1;
    }
    static String ans = "";
    public static void longestprefix(Node root, StringBuilder temp){
        if(root == null){
            return;
        }
        for(int i = 0;i<26;i++){
            if(root.children[i]!=null && root.children[i].eow == true){
                char c = (char)(i+'a');
                temp.append(c);
                if(temp.length()>ans.length()){
                    ans = temp.toString();
                }
                longestprefix(root.children[i], temp);
                temp.deleteCharAt(temp.length()-1);
            }
        }
    }




    public static void main(String args[]){
        // String words[] = {"i","like","samsung","mobile"};
        // for(int i = 0;i<words.length;i++){
        //     insert(words[i]);
        // }
        // System.out.println(search("Ther"));

        // System.out.println(wordbreakproblem("ilikesamsung"));

        // String word[] = {"zebra","dove","duck","dog"};
        // root.freq = -1;
        // for(int i = 0;i<word.length;i++){
        //     insert(word[i]);
        // }
        // prefixword(root, "");
        // String str = "ababa";
        // for(int i = 0;i<str.length();i++){
        //     String suffix = str.substring(i); 
        //     insert(suffix);
        // }
        
        // System.out.println(countnodes(root));
    

    String words[] = {"a", "app", "ap","appl","apple","banana", "apply"};
    for(int i =0;i<words.length;i++){
        insert(words[i]);
    }
    longestprefix(root,new StringBuilder(""));

    System.out.println(ans);
}

}
