class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
       StringBuilder str = new StringBuilder();
       HashMap<Character,HashSet<Character>> map = new HashMap<>();
       
       for(int i=0;i<mappings.length;i++){
        map.putIfAbsent(mappings[i][0],new HashSet<>());
        map.get(mappings[i][0]).add(mappings[i][1]);
       }

       for(int i=0;i<=s.length()-sub.length();i++){
        boolean poss = true;
        for(int j=0;j<sub.length();j++){
            char schar = s.charAt(i+j);
            char subchar = sub.charAt(j);
            if(schar!=subchar && (!map.containsKey(subchar) || !map.get(subchar).contains(schar))){
                poss = false;
                break;
            }
        }
        if(poss) return true;
       }
       return false;
    }
}