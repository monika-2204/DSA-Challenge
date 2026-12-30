class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        for(int i=0;i<n;i++){
            String ch = arr[i];
            boolean found = false;
            for(int j=0;j<n;j++){
                if(i==j) continue;
                if(ch.equals(arr[j])){
                    found = true;
                }
            }
            if(found==false){
                k--;
                if(k==0){
                    return ch;
                }
            }
        }
        return "";
    }
}