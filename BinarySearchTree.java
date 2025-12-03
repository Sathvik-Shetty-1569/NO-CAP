import java.util.*;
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

        public static boolean Search(Node root, int v){
            if(root == null){
                return false;
            }
            if(v == root.data){
                System.out.println("The value "+v+" is there in the binary search");
                return true;
            }
            if(root.data>v){
            return Search(root.left, v);
            }
            else{
            return Search(root.right, v);
            }
        }

        public static Node delete(Node root, int v){
            if(root == null){
                return null;
            }
            if(v<root.data){
                root.left = delete(root.left, v);
            }
            else if(root.data<v){
                root.right = delete(root.right, v);
            }
else{
            if(root.left==null && root.right==null){
                return null;
            }
            if(root.left ==null){
                return root.right;
            }
            else if(root.right == null){
                return root.left;
            }
            else{
                Node IS = findOrderofSuccessor(root.right);
                root.data = IS.data;
                root.right = delete(root.right, IS.data);
            }
        }
            return root;
        }

        public static Node findOrderofSuccessor(Node root){
            while(root.left!=null){
                root = root.left;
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

            public static void printinrange(Node root,int i, int j){
                if(root == null){
                    return ;
                }
                if(root.data<i){
                    printinrange(root.right, i, j);
                }
                else if(root.data>j){
                    printinrange(root.left, i, j);
                }
                else if(i<=root.data && root.data<=j ){
                    System.out.print(root.data+" ");
                    printinrange(root.left, i, j);
                    printinrange(root.right, i, j);
                }
        }

        public static void roottoleaf(Node root,ArrayList<Integer>arr){
            if(root == null){
               
            return;
        }
        arr.add(root.data);
        
        roottoleaf(root.left, arr);
        roottoleaf(root.right, arr);
        if(root.left == null && root.right==null){
         for(int i = 0;i<arr.size();i++){
                System.out.print(arr.get(i)+" ");
            }
            System.out.print(" -> ");
    }
            arr.remove(arr.size()-1);
            return;
        
        }
static ArrayList<Integer> list = new ArrayList<>();
        public static void validatebst(Node root,ArrayList<Integer>list){
        if(root == null){
            return ;
        }
        validatebst(root.left,list);
        list.add(root.data);
        validatebst(root.right,list);
        }

        public static boolean validateapproach1(Node root){
            validatebst(root, list);
            for(int i=0;i<list.size()-1;i++){
                if(list.get(i)>list.get(i+1)){
                    return false;
                }
            }
            return true;
        }

        public static boolean validatebstapproach2(Node root,Node min,Node max){
            if(root == null){
                return true;
            }
            if(max!=null && max.data<=root.data){
                return false;
            }
            else if(min!=null && min.data>=root.data){
                return false;
            }

            return validatebstapproach2(root.left,min,root)&&validatebstapproach2(root.right,root,max);

        }

        public static Node createmirror(Node root){
            if(root == null){
                return null;
            }

            Node left = createmirror(root.left);
            Node right = createmirror(root.right);

            root.left = right;
            root.right = left;

            return root;
        }

        public static Node sortedtobalance(int sortedarr[],int st, int ed){
            if(st>ed){
                return null;
            }
            int mid = (st+ed)/2;
            Node newnode = new Node(sortedarr[mid]);
            newnode.left = sortedtobalance(sortedarr, st, mid-1);
            newnode.right = sortedtobalance(sortedarr, mid+1, ed);
            return newnode;
        }

        public static void getinorderarray(Node root, ArrayList<Integer>ls){
            if(root == null){
                return;
            }
            getinorderarray(root.left, ls);
            ls.add(root.data);
            getinorderarray(root.right, ls);
        }

        public static void bsttobalancebst(Node root){
            if(root == null){
                System.out.println("Binary Search Tree is Empty");
                return ;
            }
            ArrayList<Integer> ls = new ArrayList<>();
            getinorderarray(root,ls);

           Node newnode = sortedlisttoBBST(ls,0,ls.size()-1);
            inorder(newnode);
        }

        public static Node sortedlisttoBBST(ArrayList<Integer>ls, int st, int ed){
            if(st>ed){
                return null;
            }
            int mid = (st+ed)/2;
            Node newnode = new Node(ls.get(mid));
            newnode.left = sortedlisttoBBST(ls, st, mid-1);
            newnode.right  = sortedlisttoBBST(ls, mid+1, ed);

            return newnode ;
        }

        static class Info{
            boolean bst;
            int size;
            int max;
            int min;

            public Info(boolean bst, int size, int max, int min){
                this.bst = bst;
                this.size = size;
                this.max = max;
                this.min = min;
            }
    
        }

        static int maxBST = 0;

        public static Info largestBSTinBT(Node root){
            if(root == null){
                return new Info(true,0,Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
            Info leftInfo = largestBSTinBT(root.left);
            Info rightInfo = largestBSTinBT(root.right);
            int size = leftInfo.size+rightInfo.size+1;
            int min = Math.min(root.data,Math.min(leftInfo.min,rightInfo.min));
            int max = Math.max(root.data , Math.max(rightInfo.min, rightInfo.max));

            if(root.data>=leftInfo.max && root.data<=rightInfo.min){
                return new Info(false, size, max, min);
            }
            if(leftInfo.bst && rightInfo.bst){
                maxBST = Math.max(maxBST,size);
                return new Info(true, size, max, min);
            }
            return new Info(false, size, max, min);
        }

        public static void mergebst(Node root1, Node root2){
            ArrayList<Integer> ls = new ArrayList<>();
            ArrayList<Integer> ls1 = new ArrayList<>();

            getinorderarray(root2, ls);
            getinorderarray(root2, ls1);

            ArrayList<Integer> finalls = new ArrayList<>();
            int i = 0;
            int j = 0;
            int k = 0;
            while(i<=ls.size()-1&&j<=ls1.size()-1){
                if(ls.get(i)<=ls1.get(j)){
                    finalls.add(ls.get(i));
                    i++;
                    k++;
                }
                else {
                    finalls.add(ls1.get(j));
                    j++;
                }
                 
                    k++;
            }

                        while(i<=ls.size()-1){
                            finalls.add(ls.get(i));
                                i++;
                                k++;
                        }
                         while(j<=ls.size()-1){
                            finalls.add(ls.get(j));
                                j++;
                                k++;
                        }

                        Node newnode = sortedlisttoBBST(finalls, 0, finalls.size()-1);
                        inorder(newnode);



        }
    public static void main(String args[]){
        BST bs = new BST();
        Node root = null;
        int arr[] = {2,3,5,1,6};
        for(int i = 0;i<arr.length;i++){
           root = bs.insert(arr[i], root);
        }
        inorder(root);
        System.out.println();

        // bs.Search(root,3);
        // System.out.println();

        // root = bs.delete(root, 6);
        // inorder(root);
        // System.out.println();

        // printinrange(root,2,6);
        // System.out.println();
    // ArrayList<Integer> a = new ArrayList<>();
    //     roottoleaf(root,a);

        // System.out.println(validateapproach1(root));
        
        // System.out.println(validatebstapproach2(root,null,null));
        // System.out.println();

        Node mirror = createmirror(root);
        inorder(mirror);
        System.out.println();

        int sortedarr[] = {1,3,4,6,7};
        Node BBT = sortedtobalance(sortedarr,0,sortedarr.length-1);
        inorder(BBT);   
        System.out.println();

        bsttobalancebst(root);
        System.out.println();

        System.out.println(largestBSTinBT(root).size);

        mergebst(root,mirror);

        
    }
}
