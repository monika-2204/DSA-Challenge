class Solution {

    int sum(int num){
        int sum = 0;
        while(num!=0){
            int rem = num%10;
            sum+=rem;
            num/=10;
        }
        return sum;
    }
    
    public long countPairs(int[] nums, int d) {

        int n = nums.length;
        long count = 0;
        
        if(n<d) return 0;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int j=0;j<n;j++){
            if(j-d>=0){
                int ds = sum(nums[j-d]);
                map.put(ds,map.getOrDefault(ds,0)+1);
            }
            int curr = sum(nums[j]);
            count+= map.getOrDefault(curr,0);
        }

        return count;
    }
}