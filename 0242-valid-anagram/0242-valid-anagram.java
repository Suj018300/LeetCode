class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] feq = new int[26];
        for (int i = 0; i< s.length(); i++) {
            feq[s.charAt(i) - 'a']++;
            feq[t.charAt(i) - 'a']--;
        }

        for (int count=0; count<feq.length; count++) {
            if (feq[count] != 0) {
                return false;
            }
        }
        return true;
    }
}