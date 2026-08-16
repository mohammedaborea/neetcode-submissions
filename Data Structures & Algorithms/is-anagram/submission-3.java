class Solution {
    public boolean isAnagram(String s, String t) {
        boolean result = false;

        if (s.length() == t.length()) {
            char[] letter1 = new char[s.length()];
            char[] letter2 = new char[t.length()];

            for (int i = 0; i < s.length(); i++) {
                letter1[i] = s.charAt(i);
                letter2[i] = t.charAt(i);
            }

            Arrays.sort(letter1);
            Arrays.sort(letter2);

            for (int i = 0; i < letter1.length; i++) {
                if (letter1[i] != letter2[i]) {
                    result = false;
                    break;
                } else {
                    result = true;
                }
            }
        } else {
            result = false;
        }

        return result;
    }
}