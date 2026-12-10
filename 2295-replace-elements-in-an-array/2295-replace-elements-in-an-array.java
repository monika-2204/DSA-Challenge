class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        
        int[] freq = new int[1000001];
        
        for(int i=0;i<n;i++){
            freq[nums[i]] = i;
        }

        for(int i=0;i<m;i++){
            int oldval = operations[i][0];
            int newval = operations[i][1];

            int idx = freq[oldval];
            nums[idx] = newval;
            freq[newval] = idx;
        }
        return nums;
    }
}