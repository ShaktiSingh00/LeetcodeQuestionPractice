class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> hmap = new HashMap<>();
        int n = s.length();
        int m = t.length();

        if(n != m) return false;

        for(int i=0;i<n;i++){
            char c = s.charAt(i);
            hmap.put(c,hmap.getOrDefault(c,0)+1);
        }

        for(int i=0;i<m;i++){
            char c = t.charAt(i);
            if(hmap.get(c) != null){
                if(hmap.get(c)==1){
                    hmap.remove(c);
                }else{
                    hmap.put(c, hmap.get(c)-1);
                }
            }
        }

        return hmap.isEmpty();
    }
}