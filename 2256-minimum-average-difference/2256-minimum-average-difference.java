class Solution {
    public int minimumAverageDifference(int[] nums) {

        long sum = 0;
        int n = nums.length;
        long prefixsum = 0;

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }

        long diff = Long.MAX_VALUE;
        int idx = 0;

        for(int i=0;i<n;i++){
            prefixsum += nums[i];
            long avg1 = prefixsum / (i+1);

            long avg2 = 0;

            if(i!=n-1){
                avg2 = (sum-prefixsum)/(n-i-1);
            }
            
            long mindiff = Math.abs(avg2-avg1);
            if(mindiff < diff){
                diff = mindiff;
                idx = i;
            }
        }
        return idx;
    }
}