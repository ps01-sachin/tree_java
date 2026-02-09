import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class binary_tree_implementation {

    public static void main(String[] args) {
            // creating a tree 
            TreeNode root = new TreeNode(1);
            root.left = new TreeNode(2);
            root.right = new TreeNode(3);
            root.left.left = new TreeNode(4);
            root.left.right = new TreeNode(5);
    
            // creating object of class to call the function
            TreeNode obj = new TreeNode();
            // calling the function for Inorder traversal
            List<Integer> inorder_list = obj.inorderTraversal(root);
            System.out.println("Inorder Traversal: " + inorder_list);
    
            // calling the function for PreOrder traversal
            List<Integer> preorder_list = obj.preoderTraversal(root);
            System.out.println("Preorder Traversal: " + preorder_list);
    
            // calling the function for PostOrder traversal
            List<Integer> postorder_list = obj.postorderTraversal(root);
            System.out.println("Postorder Traversal: " + postorder_list);
    
            // calling the function for Level order traversal
            List<List<Integer>> levelorder_list = obj.levelorderTraversalBFS(root);
            System.out.println("Level order Traversal: " + levelorder_list);

            // calling the function for height of tree
            int height = obj.heightOfTree(root);    
            System.out.println("Height of tree: " + height);

            // calling the function for check the tree is balanced or not
            boolean is_balanced = obj.isBalanced(root);
            System.out.println("Is the tree balanced? " + is_balanced);

            // calling the function for balance a tree
            TreeNode balanced_root = obj.balanceBinaryTree(root);   
                List<Integer> balanced_inorder_list = obj.inorderTraversal(balanced_root);
                System.out.println("Inorder Traversal of Balanced Tree: " + balanced_inorder_list);
    }
}

// class for TreeNode with their definition 
class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    // constructor for empty tree creation 
    TreeNode(){}
    // constructor single node 
    TreeNode(int val){
        this.val = val;
        // left pointer = null
        // right pointer = null
    }
    // constructor for root node value and left node pointer and rigth node pointer 
    TreeNode(int val, TreeNode left, TreeNode right){
        this.val = val;
        this.left = left;
        this.right = right;
    }


// function for Inorder traversal 
    // here we are going to store the in-order traversal in a list 
    public List<Integer> inorderTraversal(TreeNode root){
        List<Integer> list = new ArrayList<>();
        // now applying inorder_traversal;
        inorder_trav(root,list);
        return list;
    }
    private void inorder_trav(TreeNode  root, List<Integer> list)// this fuction is part of calculation inorder trav so it declear as private
    {
        if(root == null)// base case ;
        {
            return ;
        }
        inorder_trav(root.left, list); // applying inorder_trav in left subtree;
        list.add(root.val);
        inorder_trav(root.right, list);
    }
    

// function for PreOrder traversal 
    public List<Integer> preoderTraversal(TreeNode root){
        List<Integer> list = new ArrayList<>();
        // now applying pre order traversal
        preorder_trav(root, list);
        return list;

    }
    private void preorder_trav(TreeNode root, List<Integer> list){
        if(root == null){
            return;
        }
        list.add(root.val);
        preorder_trav(root.left, list);
        preorder_trav(root.right, list);
    }
// function for PostOrder traversal 
    public List<Integer> postorderTraversal(TreeNode root){
        List<Integer> list = new ArrayList<>();
        // now applying post order taversal
        postorder_trav(root,list);
        return list;
    }
    private void postorder_trav(TreeNode root, List<Integer> list){
        if(root == null){
            return ;
        }
        postorder_trav(root.left, list);
        postorder_trav(root.right,list);
        list.add(root.val);
    }
// function for Level order traversal

    // BFS traversal for level order 
    /*
     * Algorithmes 
     *      root ko queue me input kro
     *      jab tak queue empty no ho 
     *          Current leve ka size = queue.sizr()
     *          utni bar node ko bahar nikalo
     *          uske children ko queue me input kro
     *      har level ko ek alag list me add kr do jist list of list bn jayegi
     * 
     */
    public List<List<Integer>> levelorderTraversalBFS(TreeNode root){
        List<List<Integer>> ans = new ArrayList<>();
        if(root ==null){
            return ans;
        }
        // use queue 
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root); // initially input root node into queue;
        while(!q.isEmpty()){
            int levelSize = q.size(); // size of current level
            // creating one single dimention list to store node of a perticular level
            List<Integer> level_list = new ArrayList<>();
            // now poll out every node of that perticular level(current level)
            for(int i =0;i<levelSize;i++){
                TreeNode node = q.poll();
                level_list.add(node.val);
                // now if the node which is going to poll out from queue if they have child then add into queue
                if (node.left!=null){
                    q.offer(node.left); // insert left node into queue; if available
                }
                if(node.right!=null){
                    q.offer(node.right); // insert right node into queue if available
                }
            }
            // add each level_list into another list
            ans.add(level_list);
        }
        return ans;
    }
// function for levelorder traversal using DFS

// function for count the height of tree
    // here we are going to find the height of tree using DFS recursion method 
    public int heightOfTree(TreeNode root){
        if(root == null){
            return 0; // height = 0;
        }
        // else find out the height of left subTree and right subTree
        int leftTreeHeight = heightOfTree(root.left);
        int rightTreeHeight = heightOfTree(root.right);
        return (1+ Math.max(leftTreeHeight,rightTreeHeight));
    }
// function for check given tree is balance or not 

    public boolean isBalanced(TreeNode root){
        int res = checkBalance(root);
        if(res ==-1){
            return false ;// mean tree is not balanced , -1 -> indecates that the tree is not balaced
        }
        return true; 
    }
    private int checkBalance(TreeNode root){
        if(root == null){
            return 0; // height of tree =0;
        }
        int leftHeight = checkBalance(root.left);
        if(leftHeight == -1){
            return -1 ;// left subtree is not balanced 
        }
        int rightHeight = checkBalance(root.right);
        if(rightHeight == -1){
            return -1 ;// right subtree is not balanced 
        }
        if(Math.abs(leftHeight-rightHeight)>1){
            return -1 ;// tree is not balanced 
        }
        return 1+Math.max(leftHeight,rightHeight); // return the height of tree if it is balanced 
    }
// function for balance a tree (not BST/AVLT){}
    // we can balance a tree by usnig any order traversal becz it is a simple tree not a BST ot AVL tree
    // so for this we use a list to stoe the node.val of tree node 
    List<TreeNode> list = new ArrayList<>();
    public TreeNode balanceBinaryTree(TreeNode root){
        if(root == null){
            return null;
        }

        collectsNode(root);

        TreeNode head = buildBalancedTree(0,list.size()-1);
        return head;
    }
    private void collectsNode(TreeNode root){
        // here we apply any order of traversal 
        // but in case of BST we apply only inorder traversal
        if(root == null){
            return ;
        }
        list.add(root);
        collectsNode(root.left);
        collectsNode(root.right);
    }
    private TreeNode buildBalancedTree(int left, int right){
        if(left>right){
            return null; // store null pointer into thier left pointer and right pointer of leaf node 

        }
        int mid =(left+right)/2;
        TreeNode root = list.get(mid);
        root.left = buildBalancedTree(left, mid-1);
        root.right = buildBalancedTree(mid+1, right);
        
        return root;
    }
}

/*
    🌳 Binary Tree – Function Summary Table


|-------------------------------------|-----------------|------------------|-------------------------------|---------------------------------------|
| Function Name                       | Time Complexity | Space Complexity | Key Points                    | Important Conditions                  |
| ----------------------------------- | --------------- | ---------------- | ----------------------------- | ------------------------------------- |
| `preorderTraversal()`               | O(n)            | O(h)             | Root → Left → Right           | Recursion stack depends on height     |
| `inorderTraversal()`                | O(n)            | O(h)             | Left → Root → Right           | BST me inorder → sorted output        |
| `postorderTraversal()`              | O(n)            | O(h)             | Left → Right → Root           | Parent node last me process hota hai  |
| `levelOrderTraversal()`             | O(n)            | O(n)             | BFS using Queue               | Queue max n nodes store kar sakti hai |
| `height(TreeNode root)`             | O(n)            | O(h)             | Height = 1 + max(left, right) | Null node → height = 0                |
| `isBalanced(TreeNode root)`         | O(n)            | O(h)             | `-1` signal = unbalanced      | `abs(lh-rh) > 1` → unbalanced         |
| `collectsNode(TreeNode root)`       | O(n)            | O(n)             | Store all TreeNode refs       | Any traversal works (non-BST)         |
| `buildBalancedTree(l, r)`           | O(n)            | O(h)             | Mid as root → balanced        | List must be filled first             |
| `balanceBinaryTree(root)` (non-BST) | O(n)            | O(n)             | Structure balance only        | BST property preserved ❌             |
|-------------------------------------|-----------------|------------------|-------------------------------|---------------------------------------|

 */


