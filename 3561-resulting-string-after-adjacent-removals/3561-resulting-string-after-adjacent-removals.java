class Solution {
    private boolean areconsecutive(char a,char b){
        int diff = Math.abs(a-b);
        return diff ==1 || diff==25;
    }
    public String resultingString(String s) {
        StringBuilder str = new StringBuilder(s.length());
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            int len = str.length();
            if(len>0 && areconsecutive(str.charAt(len-1),c)){
                str.deleteCharAt(len-1);
            }else{
                str.append(c);
            }
        }
        return str.toString();
    }
}