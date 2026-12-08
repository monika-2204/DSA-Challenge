class Solution {
    public int trap(int[] height) {
        
        int n = height.length;
        int total = 0;
        int low = 0;
        int high = n-1;
        
        int leftmax = 0;
        int rightmax = 0;

        while(low<high){
            if(height[low]<height[high]){
                leftmax = Math.max(leftmax,height[low]);
                total += leftmax - height[low];
                low++;
            }else{
                rightmax = Math.max(rightmax,height[high]);
                total += rightmax - height[high];
                high--;
            }
        }
        return total;
    }
}