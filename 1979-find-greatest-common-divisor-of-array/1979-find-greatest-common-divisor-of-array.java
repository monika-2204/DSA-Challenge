class Solution {
    public int gcd(int a, int b){
        while(b!=0){
            int rem = a%b;
            a=b;
            b=rem;
        }
        return a;
    }
    public int findGCD(int[] nums) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int j=0;j<nums.length;j++){
            if(nums[j]<min){
                min = nums[j];
            }
            if(nums[j]>max){
                max = nums [j];
            }
        }
        int gcd = gcd(min, max);
        return gcd;
    }
}