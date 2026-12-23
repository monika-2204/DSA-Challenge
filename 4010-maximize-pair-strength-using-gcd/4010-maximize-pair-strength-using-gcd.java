class Solution {
    int gcd(int a,int b){
        if(b==0) return a;
        return gcd(b,a%b);
    }
    public long maxPairStrength(int[] nums) {
        long strength = Long.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if(i==j) continue;
                int gc = gcd(nums[i],nums[j]);
                long g = (long)gc*gc;
                long p = (long)nums[i]*nums[j];
                strength = Math.max(strength,p/g);
            }
        }
        return strength;
    }
}