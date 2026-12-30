package Revision;

class Main{
    public static void main(String args[]){
        TreeNode<Integer> node1=new TreeNode(2);
        TreeNode<Integer> node2=new TreeNode(3);
        TreeNode<Integer> node3=new TreeNode(4);

        // TreeNode node1=new TreeNode(2);
        // TreeNode node2=new TreeNode(3);
        // TreeNode node3=new TreeNode(4);

        node1.left=node2;
        node1.right=node3;

        System.out.println(node1.val+" "+node1.left.val+ " "+node1.right.val);
    }

}

class TreeNode<T>{
    T val;
    TreeNode<T> left;
    TreeNode<T> right;

    public TreeNode(T val){
        this.val=val;
    }

    // int val;
    // TreeNode left;
    // TreeNode right;

    // public TreeNode(int val){
    //     this.val=val;
    // }
    
}





