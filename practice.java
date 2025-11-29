import java.util.*;
import java.util.LinkedList;
public class practice {

    static class Node {
        int data ;
        Node left;
        Node right ;
        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

     class BinaryTree{

        static int idx = -1;
        public static Node buildtree(int arr[]){
                        idx++;

            if(arr[idx] == -1){
                return null;
            }
            Node node = new Node(arr[idx]);
            node.left = buildtree(arr);
            node.right = buildtree(arr);

            return node;
        }

        public static void preorder(Node root){
            if(root == null){
                return;
            }
            System.out.print(root.data+" ");
            preorder(root.left);
            preorder(root.right);
        }

        public static void levelorder(Node root){
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);

            while(true){
            Node curr = q.remove();
            if(curr!=null){
                System.out.print(curr.data+" ");
                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
            }
            else{
                if(q.isEmpty()){
                    break;
                }
                System.out.println();
                q.add(null);
            }
        }
        }

        
    }

    static class Info{
        int hd;
        Node node;
        Info(Node node, int hd){
            this.hd = hd;
            this.node = node;
        }
    }


    public static void topviewoftree(Node root){
        Queue<Info> q = new LinkedList<>();
        HashMap<Integer,Node> h = new HashMap<>();
        q.add(new Info(root, 0));
        q.add(null);
        int min = 0;
        int max = 0;

        while(!q.isEmpty()){
            Info curr = q.remove();
            if(curr!=null){
                if(!h.containsKey(curr.hd)){
                    h.put(curr.hd, curr.node);
                }
                if(curr.node.left!=null){
                    q.add(new Info(curr.node.left, curr.hd-1));
                    min = Math.min(min, curr.hd-1);

                }
                if(curr.node.right!=null){
                    q.add(new Info(curr.node.right, curr.hd+1));
                    max = Math.max(max, curr.hd+1);

                }
            }
            else{
                if(q.isEmpty()){
                    break;
                }
                else{
                q.add(null);
                }
            }
        }

        for(int i = min;i<=max;i++){
            System.out.print(h.get(i).data+" ");
        }
    }




    public static void main(String args[]) {
        int arr[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        practice p = new practice();
        BinaryTree bt = p.new BinaryTree();
        Node root = bt.buildtree(arr);
        bt.preorder(root);
        System.out.println();
        bt.levelorder(root);
        System.out.println();
        topviewoftree(root);



    }
}
   
