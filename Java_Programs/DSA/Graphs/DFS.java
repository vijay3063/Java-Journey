import java.util.*;

public class DFS {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>(
            Arrays.asList(
                new ArrayList<>(), // node 0
                new ArrayList<>(Arrays.asList(2,3)),       // node 1
                new ArrayList<>(Arrays.asList(1,5,6)),    // node 2
                new ArrayList<>(Arrays.asList(1,4,7)),       // node 3
                new ArrayList<>(Arrays.asList(3,8)),                 new ArrayList<>(Arrays.asList(2,3)),       // node 1
                new ArrayList<>(Arrays.asList(2)),    // node 2
                new ArrayList<>(Arrays.asList(2)),       // node 3
                new ArrayList<>(Arrays.asList(3,8)),  // node 4
                new ArrayList<>(Arrays.asList(4,7))  // node 4
            )
        );

        int v = 9;
        ArrayList<Integer> ans = dfsOfGraph(v, adj);
        System.out.println(ans); 
    }


}