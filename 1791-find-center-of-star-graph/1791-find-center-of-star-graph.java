class Solution {
    public int findCenter(int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<=edges.length+1;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int src = edges[i][0];
            int dest = edges[i][1];
            adj.get(src).add(dest);
            adj.get(dest).add(src);
        }
        for(int i=1;i<=edges.length+1;i++){
            int node = adj.get(i).size();
            if(node==edges.length){
                return i;
            }
        }
        return -1;
    }
}