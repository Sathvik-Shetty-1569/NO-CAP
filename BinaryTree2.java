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
    }
}
