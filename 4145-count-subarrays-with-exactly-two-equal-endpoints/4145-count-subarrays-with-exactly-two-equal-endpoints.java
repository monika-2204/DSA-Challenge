class Solution {
    public int countSubarrays(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        
        int count=0;

        for(int num: nums){
            int freq = map.getOrDefault(num,0);
            if(freq>0){
                count++;
            }
            map.put(num,freq+1);
        }
        return count;
    }
}