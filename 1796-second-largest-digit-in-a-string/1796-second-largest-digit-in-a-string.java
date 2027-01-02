class Solution {
    public int secondHighest(String s) {
        List<Integer> ans = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='1' || ch=='2' || ch=='3' || ch == '4' || ch=='5' || ch=='6' || ch=='7' || ch == '8' || ch == '9' || ch == '0'){
                set.add(ch -'0');
            }
        }
        if(set.isEmpty() || set.size()==1) return -1;
        ans.addAll(set);
        Collections.sort(ans);
        return ans.get(ans.size()-2);
    }
}