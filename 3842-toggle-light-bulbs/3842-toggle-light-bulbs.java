class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean []vis = new boolean[101];
        Arrays.fill(vis,false);
        for(int i=0;i<bulbs.size();i++){
            vis[bulbs.get(i)] = !vis[bulbs.get(i)];
        }
        
        List<Integer> ans = new ArrayList<>();
        for(int i=1;i<101;i++){
            if(vis[i]==true){
                ans.add(i);
            }
        }
        return ans;
    }
}