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

        public static void preorder(Node root){
            if(root == null){
                System.out.print("-1 ");
                return ;
            }
            System.out.print(root.data+" ");
            preorder(root.left);
            preorder(root.right);
        }
    }
    public static void main(String args[]){
        int arr[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BT bt= new BT();
        Node root = bt.buildtree(arr);
        System.out.println(root.data);
        bt.preorder(root);


    }
}
