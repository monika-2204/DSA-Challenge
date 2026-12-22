class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        if(map.size()<=k) return 0;

        int count = 0;
        List<Integer> li = new ArrayList<>(map.values());
        Collections.sort(li);
        for(int i=0;i<map.size()-k;i++){
            count+=li.get(i);
        }
        return count;
    }
}