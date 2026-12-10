class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        List<Integer> res = new ArrayList<>();

        HashSet<Integer> freq = new HashSet<>();

        for(int i=0;i<n;i++){
            freq.add(nums[i]);
        }

        int idx = 1;

        while(idx<=n){
            if(!freq.contains(idx)){
                res.add(idx);
            }
            idx++;
        }
        return res;
    }
}