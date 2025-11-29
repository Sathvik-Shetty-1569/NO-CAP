import java.util.*;
import java.util.LinkedList;
public class BinaryTree {

    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BT{
            static int idx = -1;
        public static Node buildtree(int arr[]){
            idx++;
            if(arr[idx]==-1){
                return null;
            }
            Node newnode = new Node(arr[idx]);
            newnode.left = buildtree(arr);
            newnode.right = buildtree(arr);

            return newnode;
        }

        public static void preorder(Node root){  //O(n)
            if(root == null){
                // System.out.print("-1 ");
                return ;
            }
            System.out.print(root.data+" ");
            preorder(root.left);
            preorder(root.right);
        }

        public static void inorder(Node root){
            if(root == null){
                return;
            }
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
        }

        public static void postorder(Node root){

            if(root==null){
                return;
            }

            postorder(root.right);
            postorder(root.left);
            System.out.print(root.data+" ");
        }

        

        public static void levelordertraversal(Node root){ //Using Queue ||
            if(root == null){
                return;
            }
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);

            while(!q.isEmpty()){
                Node currNode = q.remove();
                if(currNode != null){
                    System.out.print(currNode.data+" ");
                    if(currNode.left != null){
                        q.add(currNode.left);
                    }
                    if(currNode.right != null){
                        q.add(currNode.right);
                    }
                }
                else{
                    System.out.println();
                    if(q.isEmpty()){
                        break;
                    }
                    else{
                        q.add(null);
                    }
                }
            }
        }


        public static int height(Node root){
            if(root == null){
                return 0;
            }
            int lh = height(root.left);
            int rh = height(root.right);
            return Math.max(lh,rh)+1;
        }

        public static int nodecount(Node root){
            if(root == null){
                return 0;
            }
            int lh = nodecount(root.left);
            int rh = nodecount(root.right);

            return lh+rh+1;
        }

        public static int sumofnodes(Node root){
            if(root == null){
                return 0;
            }
            int lh = sumofnodes(root.left);
            int rh = sumofnodes(root.right);

            return lh+rh+root.data;
        }

          static class info{
            int height;
            int diameter;
            public  info(int height, int diameter){
                this.height = height;
                this.diameter = diameter;
            }
        }

        public static int diameter(Node root){ //Approach 1 = 0(n^2)
            if(root == null){
                return 0;
            }
            int ld = diameter(root.left);
            int rd = diameter(root.right);
            int lh = height(root.left);
            int rh = height(root.right);

            int selfd = lh+rh+1;

            return Math.max(selfd, Math.max(ld,rd));
        }


        public static info diameteropti(Node root){ //Approach 2 = 0(n)
            if(root == null){
                return new info(0,0);
            }
            info lhinfo = diameteropti(root.left);
            info rhinfo = diameteropti(root.right);

            int diameter = Math.max(lhinfo.height+rhinfo.height+1,Math.max(lhinfo.diameter, rhinfo.diameter));
            int height = Math.max(lhinfo.height,rhinfo.height) + 1;

            return new info(height, diameter);
        }
        
    }
    public static void main(String args[]){
        int arr[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BT bt= new BT();
        Node root = bt.buildtree(arr);
        System.out.println(root.data);
        bt.preorder(root);
        System.out.println();
        bt.inorder(root);
        System.out.println();
        bt.postorder(root);
        System.out.println();
        bt.levelordertraversal(root);
        System.out.println("Height of the Binary Tree is "+bt.height(root));
        System.out.println("Height of the Binary Tree is "+bt.nodecount(root));
        System.out.println("Sum of node of the Binary Tree is "+bt.sumofnodes(root));
        System.out.println("Diameter of the Binary Tree is "+bt.diameter(root));
        System.out.println("Diameter of the Binary Tree is "+bt.diameteropti(root).diameter);






        

    }
}
