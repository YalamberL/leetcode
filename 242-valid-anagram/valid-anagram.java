class Solution {
    public boolean isAnagram(String s, String t) {
        
        char[] chars = s.toCharArray();
        char[] charsT = t.toCharArray();

        Arrays.sort(chars);
        Arrays.sort(charsT);

        String s1 = new String(chars);
        String s2 = new String(charsT);

        if (s1.equals(s2)){
            return true;
        }

        return false;
    }
}