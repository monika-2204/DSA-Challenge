class Solution {
    public int secondHighest(String s) {
        int []freq = new int[10];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch>='0'  && ch<='9'){
                freq[ch-'0']++;
            }
        }
        int first = -1;
        for(int i=9;i>=0;i--){
            if(freq[i]>0){
                if(first==-1){
                    first = i;
                }else{
                    return i;
                }
        }
        }
        return -1;
    }
}