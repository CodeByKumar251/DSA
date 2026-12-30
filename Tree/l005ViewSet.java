import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class l005ViewSet{
    //1 creation of Tree
    public static class TreeNode {
        int val=0;
        TreeNode left=null;
        TreeNode right=null;

        TreeNode(int val){
            this.val=val;
        }
    } 

    //1)LevelOrder traversal(leetcode 101 https://leetcode.com/problems/binary-tree-level-order-traversal/)
    public static void LevelOrderLineWise(TreeNode root){
        if(root==null) return;
        LinkedList<TreeNode> queue=new LinkedList<>();
        queue.addLast(root);
        int level=0;

        while(!queue.isEmpty()){
            int size=queue.size();
            System.out.print("level "+level+":");
            while (size-- > 0) {
                TreeNode removeNode=queue.removeFirst();
                System.out.print(removeNode.val+",");
                if(removeNode.left!=null){
                    queue.addLast(removeNode.left);
                }
                if(removeNode.right!=null){
                    queue.addLast(removeNode.right);
                }
            }
            level++;
            System.out.println();
        }
    }

    //2)left view(GFG https://www.geeksforgeeks.org/problems/left-view-of-binary-tree/1)
    public List<Integer> leftView(TreeNode root){

        LinkedList<TreeNode> queue=new LinkedList<>();
        List<Integer> ans=new ArrayList<>();
        if(root==null) return ans;
        queue.addLast(root);

        while(!queue.isEmpty()){
            int size=queue.size();
            ans.add(queue.getFirst().val);
            while (size-->0) {
                TreeNode removeNode=queue.removeFirst();
                if(removeNode.left!=null){
                    queue.addLast(removeNode.left);
                }
                if(removeNode.right!=null){
                    queue.addLast(removeNode.right);
                }
            }
        }
        return ans;
    }

    //3)right view(leetcode https://leetcode.com/problems/binary-tree-right-side-view/description/)
    public List<Integer> rightView(TreeNode root){

        LinkedList<TreeNode> queue=new LinkedList<>();
        List<Integer> ans=new ArrayList<>();
        if(root==null) return ans;
        queue.addLast(root);

        while(!queue.isEmpty()){
            int size=queue.size();
            ans.add(queue.getFirst().val);
            while (size-->0) {
                TreeNode removeNode=queue.removeFirst();
                 if(removeNode.right!=null){
                    queue.addLast(removeNode.right);
                }
                if(removeNode.left!=null){
                    queue.addLast(removeNode.left);
                }
            }
        }
        return ans;
    }

    //5)verticle order traversal
    public void widthOfShadow(TreeNode root,int v, int[] minMax){
        if(root==null){
            return;
        }

        minMax[0]=Math.min(minMax[0], v);
        minMax[1]=Math.max(minMax[1], v);

        widthOfShadow(root.left,v-1,minMax);
        widthOfShadow(root.right,v+1,minMax);

    }

    
    class vPair{
        TreeNode node;
        int vl;

        vPair(TreeNode node,int vl){
            this.node=node;
            this.vl=vl;
        }
    }

    public ArrayList<ArrayList<Integer>> verticleOrder(TreeNode root){
        ArrayList<ArrayList<Integer>> verticle=new ArrayList<>();
        if(root==null) return verticle;

        int[] minMax=new int[2];
        widthOfShadow(root,0,minMax);
        int width=minMax[1]-minMax[0]+1;

        for(int i=0;i<width;i++){
            verticle.add(new ArrayList<>());
        }

        List<vPair> queue=new LinkedList<>();
        queue.addLast(new vPair(root,Math.abs(minMax[0])));

        //bfs
        while (!queue.isEmpty()) {
            int size=queue.size();
            while (size-->0) {
                vPair vpair=queue.removeFirst();
                TreeNode node=vpair.node;
                int vl=vpair.vl;

                verticle.get(vl).add(node.val);

                if(node.left!=null){
                    queue.addLast(new vPair(node.left, vl-1));
                }
                if(node.right!=null){
                    queue.addLast(new vPair(node.right, vl+1));
                }
            }
            
        }
        return verticle;
    }



}