import java.util.List;
import java.util.ArrayList;

public class l202{

    // 2.1.1 -> top to buttom(return type) real recursion 
    public static List<String> getSubssequence(String str){
        if(str.length()==0){
            List<String> base=new ArrayList<>();
            base.add("");
            return base;
        }
         
        //faith
        List<String> recAns=getSubssequence(str.substring(1));

        List<String> ans=new ArrayList<>();
        for(String sub:recAns){
            //attcahed with str[0]
            ans.add(str.charAt(0)+sub);
            //attach as it is
            ans.add(sub);
        }

        return ans;
    }

    // 2.1.2-> buttom to top approach(void type)
    public static List<String> getSubsequence2(String str){
        List<String> result=new ArrayList<>();
        System.out.println(getSubsequence2(str,result,"",0));
        return result;
    }

    public static int getSubsequence2(String str, List<String> ans, String sub, int idx){
        if(idx==str.length()){
            ans.add(sub);
            return 1;
        }

        //pick
        int recAns=getSubsequence2(str, ans, sub+str.charAt(idx), idx+1);
        //not pick
        recAns+=getSubsequence2(str, ans, sub, idx+1);

        return recAns;
    }

    //2.2.1)get maze path can move in horizontal, vertical and digonal with 1 
    // step (top to buttom/ return type)
    public static List<String> mazePath_HVD(int sr, int sc, int er, int ec){
        //base case
        if(sr==er && sc==ec){
            List<String> base=new ArrayList<>();
            base.add("");
            return base;
        }

        //edge case
        if(sr>er || sc>ec){
            return new ArrayList<>();
        }

        //faith
        List<String> hPath=mazePath_HVD(sr, sc+1, er, ec);
        List<String> vPath=mazePath_HVD(sr+1, sc, er, ec);
        List<String> dPath=mazePath_HVD(sr+1, sc+1, er, ec);

        //my operation
        List<String> paths=new ArrayList<>();
        for(String path:hPath){
            paths.add("h"+path);
        }

        for(String path:vPath){
            paths.add("v"+path);
        }

        for(String path: dPath){
            paths.add("d"+path);
        }

        return paths;

    }

    //2.2.2)get maze path can move in horizontal, vertical and digonal with 1
    //  step (buttom to top/ void type)
    public static List<String> mazePath_HVD2(int sr, int sc, int er, int ec){
        List<String> paths=new ArrayList<>();
        System.out.println(mazePath_HVD2(sr, sc, er, ec, paths, ""));
        return paths;
    }

    public static int mazePath_HVD2(int sr, int sc, int er, int ec, List<String> paths, String path){
        //base case
        if(sr==er && sc==ec){
            paths.add(path);
            return 1;
        }

        if(sr>er || sc>ec){
            return 0;
        }
        
        //move horizontal
        int hPaths=mazePath_HVD2(sr, sc+1, er, ec, paths,path+"h");

        //move verticle
        int vPaths=mazePath_HVD2(sr+1, sc, er, ec,paths,path+"v");

        //move digonal
        int dPaths=mazePath_HVD2(sr+1, sc+1, er, ec,paths,path+"d");

        return hPaths+vPaths+dPaths;
    }


    //2.2.3)get maze path multi can move in horizontal, vertical and digonal 
    // with maximum possible step (top to buttom/ return type)
    public static List<String> mazePath_HVD_multi(int sr, int sc, int er, int ec){
        //base case
        if(sr==er && sc==ec){
            List<String> base=new ArrayList<>();
            base.add("");
            return base;
        }

        List<String> paths=new ArrayList<>();

        for(int jump=1;jump+sc<=ec;jump++){
            List<String> hPath=mazePath_HVD_multi(sr, sc+jump, er, ec);
            for(String path:hPath){
                paths.add("h"+jump+path);
            }
        }

        for(int jump=1;jump+sr<=er;jump++){
            List<String> vPath=mazePath_HVD_multi(sr+jump, sc, er, ec);
            for(String path:vPath){
                paths.add("v"+jump+path);
            }
        }

        for(int jump=1;jump+sr<=er && jump+sc<=ec;jump++){
            List<String> dPath=mazePath_HVD_multi(sr+jump, sc+jump, er, ec);
            for(String path: dPath){
                paths.add("d"+jump+path);
            }
        }

        return paths;

    }
    


    //2.2.4)get maze path multi can move in horizontal, vertical and digonal 
    // with maximum possible step (buttom to top/ void type)
    public static List<String> mazePath_HVD_multi2(int sr, int sc, int er, int ec){
        List<String> paths=new ArrayList<>();
        System.out.println(mazePath_HVD_multi2(sr, sc, er, ec, paths, ""));
        return paths;
    }

    public static int mazePath_HVD_multi2(int sr, int sc, int er, int ec, List<String> paths, String path){
         //base case
        if(sr==er && sc==ec){
            paths.add(path);
            return 1;
        }
        
        //move horizontal
        int hPaths=0;
        for(int jump=1;jump+sc<=ec;jump++){
            hPaths+=mazePath_HVD_multi2(sr, sc+jump, er, ec, paths,path+"h"+jump);
        }
        
        //move verticle
        int vPaths=0;
        for(int jump=1;jump+sr<=er;jump++){
            vPaths+=mazePath_HVD_multi2(sr+jump, sc, er, ec,paths,path+"v"+jump);
        }

        //move digonal
        int dPaths=0;
        for(int jump=1;jump+sc<=ec && jump+sr<=er;jump++){
            dPaths+=mazePath_HVD_multi2(sr+jump, sc+jump, er, ec,paths,path+"d"+jump);
        }

        return hPaths+vPaths+dPaths;
    }

    // 2.3.1)rate in maze (https://www.geeksforgeeks.org/problems/rat-in-a-maze-problem/1)

    int[][] rad={ {1,0},{0,-1},{0,1},{-1,0} };
    String[] dir={"D","L","R","U"};

    public ArrayList<String> ratInMaze(int[][] maze){
        ArrayList<String> paths=new ArrayList<>();
        boolean[][] vis=new boolean[maze.length][maze[0].length];
        ratInMaze(maze, 0, 0, "", paths,vis);
        return paths;
    }

    private void ratInMaze(int[][] maze, int sr, int sc, String path, ArrayList<String> paths,
        boolean[][] vis
    ){
        int n=maze.length;
        int m=maze[0].length;

        //base case
        if(sr==n-1 && sc==m-1){
            paths.add(path);
            return;
        }

        //edge case
        if(sr==0 && sc==0 && maze[sr][sc]!=1){
            return ;
        }

        vis[sr][sc]=true;
        //faith
        for(int i=0;i<dir.length;i++){
            int row=sr+rad[i][0];
            int col=sc+rad[i][1];

            if(row>=0 && col>=0 && row<n && col<m && maze[row][col]==1 && !vis[row][col]){
                ratInMaze(maze,row, col, path+dir[i],paths,vis);
            }
        }

        vis[sr][sc]=false;

        return;
    }





    public static void main(String[] args) {

        // System.out.println(getSubssequence("abc"));
        // System.out.println(getSubsequence2("abc"));

        // System.out.println(mazePath_HVD(0, 0, 2, 2));
        // System.out.println(mazePath_HVD2(0, 0, 2, 2));

        System.out.println(mazePath_HVD_multi(0, 0, 2, 2));
        System.out.println(mazePath_HVD_multi2(0, 0, 2, 2));
        

    }
}