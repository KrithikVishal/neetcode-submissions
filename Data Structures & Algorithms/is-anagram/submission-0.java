class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> seen=new HashMap<>();
        if(s.length()!=t.length()){
            return false;
        }
        for(int i=0; i<s.length(); i++){
            char c=s.charAt(i);
            seen.put(c,seen.getOrDefault(c, 0)+1);
        }
        for(int i=0; i<t.length(); i++){
            char c=t.charAt(i);
            int r=seen.getOrDefault(c, 0)-1;
            if(r<0){
                return false;
            }
            seen.put(c, r);
        }
        return true;
    }
}
