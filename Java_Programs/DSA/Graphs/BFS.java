import java.util.*;

public class BFS {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>(
            Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 2, 3)), // node 0
                new ArrayList<>(Arrays.asList(0)),       // node 1
                new ArrayList<>(Arrays.asList(0, 4)),    // node 2
                new ArrayList<>(Arrays.asList(0)),       // node 3
                new ArrayList<>(Arrays.asList(2))        // node 4
            )
        );

        int v = 5;
        ArrayList<Integer> ans = bfsOfGraph(v, adj);
        System.out.println(ans); 
    }

	public static ArrayList<Integer> bfsOfGraph (int v, ArrayList<ArrayList<Integer>> adj) {
	    
	    ArrayList<Integer> bfs = new ArrayList<>();
	    boolean[] vis = new boolean[v];
	    Queue<Integer> q = new LinkedList<>();
	    
	    q.add(0);
	    vis[0] = true;
	    
	    while (!q.isEmpty()) {
	        int node = q.poll();
	        bfs.add(node);
	        
	        for (int it : adj.get(node)) {
	            if (vis[it] == false) {
	                vis[it] = true;
	                q.add(it);
	            }
	        }
	    }
	    return bfs;
	}
}