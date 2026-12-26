class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        HashSet<Integer> set = new HashSet<>();

        List<Integer> ans = new ArrayList<>();

        for(int i=0;i<bulbs.size();i++){
            if(set.contains(bulbs.get(i))){
                set.remove(bulbs.get(i));
            }
            else{
                set.add(bulbs.get(i));
            }
        }
        for(int n: set){
            ans.add(n);
        }
        Collections.sort(ans);
        return ans;
    }
}