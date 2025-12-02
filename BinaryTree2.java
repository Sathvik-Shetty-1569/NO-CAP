import java.util.*;
import java.util.LinkedList;
public class BinaryTree2 {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;

        }
    }

    public static boolean identical(Node MT, Node ST){ //checking

        if(MT ==null && ST == null){
            return true;
        }
        else if(MT == null || ST == null || MT.data != ST.data){
            return false;
        }

        if(!identical(MT.left, ST.left)){
            return false;
        }
        if(!identical(MT.right, ST.right)){
            return false;
        }

        return true;
    }

    public static boolean subtreecheck(Node MT, Node ST){ //Traversing
        if(MT == null){
            return false;
        }
      if(MT.data == ST.data){
        return identical(MT, ST);
      }
      
      return subtreecheck(MT.left,ST) || subtreecheck(MT.right, ST);
    }
    static class Info{
        int hd;
        Node node;
        Info(int hd, Node node){
            this.hd = hd;
            this.node = node;
        }
    }
    public static void topviewoftree(Node root){
        Queue<Info> q = new LinkedList<>();
        HashMap<Integer, Node> map= new HashMap<>();
        q.add(new Info(0, root));
        q.add(null);
        int min = 0;
        int max = 0;
        while(!q.isEmpty()){
            Info curr = q.remove();
            if(curr==null){
                if(q.isEmpty()){
                    break;
                }
                q.add(null);
            }

            else{
                if(!map.containsKey(curr.hd)){
                    map.put(curr.hd, curr.node);
                }
                if(curr.node.left!=null){
                    q.add(new Info(curr.hd-1, curr.node.left));
                    min = Math.min(min, curr.hd-1);
                }
                if(curr.node.right!=null){
                    q.add(new Info(curr.hd+1, curr.node.right));
                    max = Math.max(max, curr.hd+1);
                }
            }

        }

        for(int i = min;i<=max;i++){
            System.out.print(map.get(i).data+" ");
        }
    }

    class kinfo{
        Node node;
        int k ;

        kinfo(Node node, int k){
            this.node = node;
            this.k = k;
        }
    }


    public static void kthlevel(Node root,int k){
            if (root == null) return;

        Queue <Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        int count=1;

        while(!q.isEmpty()){
             
            Node curr = q.remove();

            if(curr!=null){
                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
                
            }
            else if(count+1 == k){
                    break;
                }
            
            else{
                if(q.isEmpty()){
                    break;
                }
                q.add(null);
                count++;      
            }
        }
         while(q.peek()!=null){
                Node temp = q.poll();
                System.out.print(temp.data+" ");
            }

            

    }
    public static void kthlevelrecursive(Node root, int k,int lvl){
        if(root==null){
            return;
        }
        if(lvl==k){
            System.out.print(root.data+" ");
            return;
        }
        kthlevelrecursive(root.left,k,lvl+1);
        kthlevelrecursive(root.right, k, lvl+1);
    }

   public static void lca1(Node root, int root1, int root2){
    if(root == null){
        return ;
    }
    ArrayList<Integer> path1 = new ArrayList<>();
    ArrayList<Integer> path2 = new ArrayList<>();

    path1 = path( root, root1, path1);
    path2 = path(root, root2, path2);
    int i = 0;
    int lowest = 0;
    while(i< path1.size() && i<path2.size() && path1.get(i) == path2.get(i)){
        lowest = path1.get(i);
        i++;
    }

    System.out.println("The Lowest Common Ancestor is "+lowest);

   }

   public static ArrayList<Integer> path(Node root, int root1, ArrayList<Integer> array){
     if (root == null) {
        return null;
    }
    if (root.data == root1) {
        return new ArrayList<>(array);   // <-- IMPORTANT FIX
    }
        array.add(root.data);
    ArrayList<Integer> left = path(root.left, root1, array);

    if (left != null) {
            array.remove(array.size() - 1);  // FIX
        return left;
    }
    
    ArrayList<Integer> right = path(root.right, root1, array);
    if (right != null) {
            array.remove(array.size() - 1);  // FIX
        return right;
    }
    array.remove(array.size() - 1);
    return null;
   }

    public static Node lca2(Node root, int root1, int root2){
        if(root == null){
            return null;
        }

        if(root.data == root1 || root.data == root2){
            return root;
        }

        Node left = lca2(root.left, root1, root2);
        Node right = lca2(root.right, root1, root2);

        if(left!=null && right!=null){
            return root;
        }

        return (left!=null)? left : right;
    }

    public static int lcadist(Node root, int v1){

    if(root == null){
        return -1;
    }
    if(root.data == v1 ){
        return 0;
    }

    int left = lcadist(root.left, v1);
    int right = lcadist(root.right, v1);

   if(left!=-1){
    return left +1;
   }
   if(right!=-1){
    return right+1;
   }
    
   return -1;
    }

    public static void minDist(Node root, int v1, int v2){
        if(root == null){
            return ;
        }
        Node newnode = lca2(root, v1, v2);
        int left = lcadist(newnode, v1);
        int right = lcadist(newnode, v2);

        System.out.println("Minimum distande is "+(left + right));
    }

    public static int kthancestor(Node root, int v,int n){
        if(root == null){
            return -1;
        }
        if(root.data == v){
            
            return 0;
        }
        int left = kthancestor(root.left,v, n);
        int right = kthancestor(root.right,v, n);
        if(left == -1 && right == -1){
            return -1;
        }
        int max = Math.max(left,right);
        if(max+1 == n){
            System.out.println(root.data);
        }
        return max+1;

    }

    public static int transformsumnodes(Node root){
        if(root == null){
            return 0;
        }
        int left = transformsumnodes(root.left);
        int right = transformsumnodes(root.right);
        int data = root.data;
        int newleft = (root.left==null)?0:root.left.data;
        int newright = (root.right==null)?0:root.right.data;
        root.data = newleft+left+newright+right;

        return data;
    }
    public static void preorder(Node root){
        if(root == null){
            return ;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }

    public static boolean univalued(Node root){
        if(root == null){
            return true;
        }

        if(root.left!=null && root.left.data!=root.data){
            return false;
        }
        if(root.right!=null && root.right.data!=root.data){
            return false;
        }

        return univalued(root.left) && univalued(root.right);
    }
    public static void main(String args[]){
        Node maintree = new Node(1);
        maintree.left = new Node(2);
        maintree.right = new Node(3);
        maintree.left.left = new Node(4);
        maintree.left.right = new Node (5);

        // Node subtree = new Node(2);
        // subtree.left = new Node(4);
        // subtree.right = new Node(5);
        // System.out.println(subtreecheck(maintree, subtree));
        
        // topviewoftree(maintree);
        // System.out.println();
        
        // kthlevel(maintree, 3);
        // System.out.println();

        // kthlevelrecursive(maintree, 3,1);
        // System.out.println();
        // lca1(maintree, 04,5);
        // System.out.println();

        // System.err.println(lca2(maintree,4,5).data);

        minDist(maintree, 4, 5);
        System.out.println();

        // kthancestor(maintree,4,1);
        // System.out.println();

        // transformsumnodes(maintree);
        // preorder(maintree);

        // System.out.println(univalued(maintree));






    }
}
