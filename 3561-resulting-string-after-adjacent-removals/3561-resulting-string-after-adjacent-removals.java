class Solution {
    private boolean areconsecutive(char a,char b){
        int diff = Math.abs(a-b);
        return diff ==1 || diff==25;
    }
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            if(!st.isEmpty() && areconsecutive(st.peek(),s.charAt(i))){
                st.pop();
            }
            else{
                st.push(s.charAt(i));
            }
        }
        StringBuilder str = new StringBuilder();
        while(!st.isEmpty()){
            str.append(st.pop());
        }
        return str.reverse().toString();
    }
}