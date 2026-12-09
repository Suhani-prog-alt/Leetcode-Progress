class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        Map<Character, Integer> mp1 = new HashMap<>();
        Map<Character, Integer> mp2 = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            mp1.put(s.charAt(i), mp1.getOrDefault(s.charAt(i), 0)+1);
        }
        for(int i = 0; i < t.length(); i++){
            mp2.put(t.charAt(i), mp2.getOrDefault(t.charAt(i), 0)+1);
        }
        for(Character S : mp1.keySet()){
            if(mp2.containsKey(S)){
                if(!mp2.get(S).equals(mp1.get(S))) return false;
            }else{
                return false;
            }
        }
        return true;
    }
}
