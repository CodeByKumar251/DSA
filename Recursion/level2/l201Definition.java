import java.util.List;
import java.util.ArrayList;

public class l201Definition {
    

    // 1.1) print number between a to b
    public void printIncreasing(int a, int b){
        if(b<a) return ;
        System.out.print(a+" ");
        printIncreasing(a+1, b);
    }

    //above recursion run like below for max(b-a+1)=5
    public void p(int a, int b){
        if(b<a) return ;
        System.out.print(a+" ");
        pp(a+1,b);
    }

    public void pp(int a, int b){
        if(b<a) return ;
        System.out.print(a+" ");
        ppp(a+1,b);
    }

    public void ppp(int a, int b){
        if(b<a) return ;
        System.out.print(a+" ");
        pppp(a+1,b);
    }

    public void pppp(int a, int b){
        if(b<a) return ;
        System.out.print(a+" ");
        ppppp(a+1,b);
    }

    public void ppppp(int a, int b){
        if(b<a) return ;
        System.out.print(a+" ");
        pppppp(a+1,b);
    }

    public void pppppp(int a, int b){
        if(b<a) return ;
    }

    //1.2) print number bteween b to a
    public void printDecreasing(int a, int b){
        if(b<a) return;
        System.out.print(b+" ");
        printDecreasing(a, b-1);
    }

    //1.2) above recursion work like below. for max(b-a+1)=5
    public void d(int a, int b){
        if(b<a) return ;
        System.out.print(b+" ");
        dd(a,b-1);
    }

    public void dd(int a, int b){
        if(b<a) return ;
        System.out.print(b+" ");
        ddd(a,b-1);
    }

    public void ddd(int a, int b){
        if(b<a) return ;
        System.out.print(b+" ");
        dddd(a,b-1);
    }

    public void dddd(int a, int b){
        if(b<a) return ;
        System.out.print(b+" ");
        ddddd(a,b-1);
    }

    public void ddddd(int a, int b){
        if(b<a) return ;
        System.out.print(b+" ");
        dddddd(a,b-1);
    }

    public void dddddd(int a, int b){
        if(b<a) return ;
    }

    //Alt of 1.2
    public void printDecreasing2(int a, int b){
        if(b<a) return ;
        printDecreasing2(a+1, b);
        System.out.print(a+" ");
    }

    //1.3) print a to b and b to a
    public void printIncreasingDecreasing(int a, int b){
        if(b<a) return;
        System.out.print(a+" ");
        printIncreasingDecreasing(a+1, b);
        System.out.print(a+" ");
    }

    //1.4) print odd and even: print odd from a to b and even from b to a
    public void printOddEven(int a, int b){
        if(b<a) return;
        if(a%2!=0) System.out.print(a+" ");
        printOddEven(a+1, b);
        if(a%2==0) System.out.print(a+" ");
    }

    //1.5) factorial
    public int factorial(int n){
        if(n<1) return 1;   //base case

        int recFact=factorial(-1); // faith
        int fact=n*recFact;        // operation

        return fact;
    }

    //1.6) power a^b, T.C= O(b)
    public float power(int a, int b){
        if(b==0) return 1;    //base case

        float recAns=b>0?power(a, b-1):power(a, b+1);  //faith
        float ans=b>0?a*recAns:(1f/a)*recAns;      //operation

        return  ans;
    }

    //power a^b,  T.C=log2(b)
    public float power2(int a, int b){
        if(b==0) return 1;  //base case

        float ans=power2(a, b/2);  // faith
        ans=b%2==0? ans*ans:a*ans*ans; //operation

        return b>0? ans: 1f/ans ; // operation + return
    }

    //1.7) printTreePath
    public int printTreePath(int n){
        if(n==1 || n==0){
            System.out.println("base: "+n);
            return n;
        }

        int ans=0;
        System.out.println("pre: "+n);
        ans+=printTreePath(n-1);

        System.out.println("in: "+n);

        ans+=printTreePath(n-2);
        System.out.println("post: "+n);

        return ans+3;
    }


    //1.8) find maximum of array
    public int findMaxOfArray(int[] arr){
        return findMaxOfArray(arr,0);
    }

    int findMaxOfArray(int[] arr, int idx){
        //base case
        if(idx==arr.length) return Integer.MIN_VALUE;
        //faith
        int recAns=findMaxOfArray(arr,idx+1);
        return Math.max(arr[idx], recAns);
    }

    //1.9) find minimum of array
    public int findMinOfArray(int[] arr){
        return findMinOfArray(arr,0);
    }

    int findMinOfArray(int[] arr, int idx){
        //base case
        if(idx==arr.length) return Integer.MAX_VALUE;
        //faith
        int recAns=findMinOfArray(arr,idx+1);
        return Math.min(arr[idx], recAns);
    }

    //1.10) find first index of element in array
    int findFirstIndex(int[] arr, int ele){
        return findFirstIndex(arr, ele,0);
    }

    public int findFirstIndex(int[] arr, int ele, int idx){
        //base case
        if(idx==arr.length){
            return -1;
        }

        if(arr[idx]==ele) return idx;
        //faith
        return findFirstIndex(arr, ele,idx+1);
    }

    //1.11) find last index of element in array
    int findLastIndex(int[] arr, int ele){
        return findLastIndex(arr, ele,0);
    }

    public int findLastIndex(int[] arr, int ele, int idx){
        //base case
        if(idx==arr.length){
            return -1;
        }

        //faith
        int index=findLastIndex(arr, ele,idx+1);
        if(index!=-1) return index;
        
        if(arr[idx]==ele) return idx;
        
        return -1;
    }

    //1.12) find all index of an array
    public List<Integer> findAllIndex(int[] arr, int ele){
        List<Integer> ans=new ArrayList<>();
        findAllIndex(arr, ele, ans, 0);
        return ans;
    }

    public void findAllIndex(int[] arr, int ele, List<Integer> ans, int idx){
        //base case
        if(idx==arr.length){
            return;
        }

        if(arr[idx]==ele){
            ans.add(idx);
        }
        findAllIndex(arr, ele, ans, idx+1);
        return;
    }

    public static void main(String[] args) {
        l201Definition obj=new l201Definition();
        // obj.printIncreasing(1,5);
        // obj.p(1,5);

        // obj.printDecreasing(1, 5);
        // obj.d(1, 5);
        // obj.printDecreasing2(1, 5);

        // obj.printIncreasingDecreasing(1, 5);
        // obj.printOddEven(1, 9);

        // System.out.println(obj.factorial(5));

        // System.out.println(obj.power(2, -3));
        //    System.out.println(obj.power2(-2, 5));

        //int[]  arr=new int[6];
        //arr[0]=5; arr[1]=3; arr[2]=-6; arr[3]=11; arr[4]=8; arr[5]=9;
        // System.out.println(obj.findMaxOfArray(arr));
        // System.out.println(obj.findMinOfArray(arr));


        int[]  arr=new int[8];
        arr[0]=-2; arr[1]=0; arr[2]=3; arr[3]=2; arr[4]=3; arr[5]=7; arr[6]=3; arr[7]=6;

        System.out.println(obj.findFirstIndex(arr, 3));
        System.out.println(obj.findLastIndex(arr, 3));
        System.out.println(obj.findAllIndex(arr, 3));

    }
    
}