import java.util.*;
public class DFSTraversal {
    static int[] vis = new int[10000];
    public static void DFS(int node , int n , ArrayList<ArrayList<Integer>>list){
        // ArrayList<Integer> arr = new ArrayList<Integer>();
        System.out.print(node + " ");
        vis[node] = 1;
        for(Integer ele :  list.get(node)){
                if(vis[ele] == 0){
                    DFS(ele , n , list);
                }
        }
    }
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        Scanner read = new Scanner(System.in);
        int n = read.nextInt();
        for(int i = 0; i < n + 1; i++){
            list.add(new ArrayList<Integer>());
        }
        int e = read.nextInt();
        for(int  i = 0; i < e; i++){
            int u = read.nextInt();
            int v = read.nextInt();
            list.get(u).add(v);
            list.get(v).add(u);
        }
        DFS(0 , n , list);
        read.close();
    }
}
