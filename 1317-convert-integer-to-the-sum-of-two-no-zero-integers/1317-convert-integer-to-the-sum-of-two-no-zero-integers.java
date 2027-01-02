class Solution {
    boolean nozero(int x){
            while(x!=0){
                int rem = x%10;
                if(rem==0) return false;
                x/=10;
            }
            return true;
        }
        
    public int[] getNoZeroIntegers(int n) {
        
        int []ans = new int[2];
        for(int i=1;i<n;i++){
            if(nozero(i) && nozero(n-i)){
                ans[0] = i;
                ans[1] = n-i;
            }
        }
        return ans;
    }
}