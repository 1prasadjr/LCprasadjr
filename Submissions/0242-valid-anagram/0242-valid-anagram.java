class Solution {
    public boolean isAnagram(String s, String t) {
        boolean isAnagram = true;
        HashMap<Character, Integer> freq = new HashMap<>();
        for(char ch : s.toCharArray()){
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }
        for(char ch : t.toCharArray()){
            freq.put(ch, freq.getOrDefault(ch, 0) - 1);
        }
        
        for(char key : freq.keySet()){
            if(freq.get(key) != 0) isAnagram = false;
        }

        return isAnagram;
    }
}

// TC => O(n + m) n = s.length() and m = t.length()
// SC => O(k) k is the number of distinct characters across both strings.