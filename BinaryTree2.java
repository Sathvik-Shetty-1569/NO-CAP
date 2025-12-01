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

    public static void lowestcommonancestor(Node root ,int root1,int root2){
        ArrayList<Integer> path1 = new ArrayList<>(); ;
        ArrayList<Integer> path2 = new ArrayList<>();
        Node curr1 = root;
        Node curr2 = root;

        while(curr1!=null && curr2!=null){
            if(curr1.data != root1){
                path1.add(curr1.data);
                curr1 = curr1.left;
            }
            if(curr2.data != root2){
                path2.add(curr2.data);
                curr2 = curr2.right;
            }
            if(curr1.data == root1){
                break;
            }
            if(curr2.data == root2){
                break;
            }
        }

        if(curr2.data != root2){
            while(curr2!=null){
                if(curr2.data != root2){
                path2.add(curr2.data);
                curr2 = curr2.right;
            }
             if(curr2.data == root2){
                break;
            }
            }
        }


        if(curr1.data != root1){
            while(curr1!=null){
                if(curr1.data != root1){
                path1.add(curr1.data);
                curr1 = curr1.right;
            }
             if(curr1.data == root1){
                break;
            }
            }
        }
        int i = 0;
        int lowestcommon = 0;
        while(path1.get(i) == path2.get(i)){
            lowestcommon = path1.get(i);
            i++;
        }
        System.out.println("The Lowest common ancestor of both the nodes is "+lowestcommon);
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
    public static void main(String args[]){
        Node maintree = new Node(1);
        maintree.left = new Node(2);
        maintree.right = new Node(3);
        maintree.left.left = new Node(4);
        maintree.left.right = new Node (5);

        Node subtree = new Node(2);
        subtree.left = new Node(4);
        subtree.right = new Node(5);

        System.out.println(subtreecheck(maintree, subtree));
        topviewoftree(maintree);
        System.out.println();
        kthlevel(maintree, 3);
        System.out.println();
        kthlevelrecursive(maintree, 3,1);

        System.out.println();
        // lowestcommonancestor(maintree, 4, 5);
        System.err.println(lca2(maintree,4,5).data);



    }
}
