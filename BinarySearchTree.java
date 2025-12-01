public class BinarySearchTree {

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
     static class BST{
        public static Node insert(int v,Node root){
            if(root==null){
                 root = new Node(v);
                return root;
            }
            if(root.data<v){
                root.right = insert(v, root.right);

            }
            else if(root.data>v){
                root.left = insert(v, root.left);
            }
            
            return root;

        }

    }

      public static void inorder(Node root){
            if(root == null){
                return;
            }
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
        }
    public static void main(String args[]){
        BST bs = new BST();
        Node root = null;
        int arr[] = {2,3,5,1,6};
        for(int i = 0;i<arr.length;i++){
           root = bs.insert(arr[i], root);
        }
        inorder(root);

    }
}
