class Solution {
    
    class pair{
        String st;
        int val ;
        pair(String s,int v){
            this.st = s;
            this.val = v;
        }
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        HashSet<String> map = new HashSet<>(wordList);

        if(!map.contains(endWord)) return 0;

        if(endWord.equals(beginWord)) return 1;

        Queue<pair> q = new LinkedList<>();
        q.add(new pair(beginWord,1));
        map.remove(beginWord);
        
        while(!q.isEmpty()){
            pair p = q.poll();
            String s = p.st;
            int v = p.val;
            
            if(s.equals(endWord)) return v;
            
            char[] arr = s.toCharArray();

            for(int i=0;i<arr.length;i++){
                char ch = arr[i];
                for(char j='a';j<='z';j++){
                    if(ch==j){
                        continue;
                    }
                    arr[i] = j;
                    String newword = new String(arr);
                    if(map.contains(newword)){
                        q.add(new pair(newword,v+1));
                        map.remove(newword);
                    }
                }
                arr[i] = ch;
            }
        }
        return 0;
    }
}