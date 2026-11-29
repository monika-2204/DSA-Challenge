class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int sr = edges[i][0];
            int de = edges[i][1];
            adj.get(sr).add(de);
            adj.get(de).add(sr);
        }
        boolean []vis = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        vis[source] =true;
        while(!q.isEmpty()){
            int node = q.poll();
            if(node==destination){
                return true;
            }
            for(int i=0;i<adj.get(node).size();i++){
                int neigh = adj.get(node).get(i);
                if(vis[neigh]==true){
                    continue;
                }
                q.add(neigh);
                vis[neigh] = true;
            }
        }
        return false;
    }
}