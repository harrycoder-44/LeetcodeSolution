class Solution {
    public String removeDuplicateLetters(String s) {
        int[] lastIndex = new int[26];
        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }

        boolean[] inResult = new boolean[26];
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (inResult[c - 'a']) continue;

            while (sb.length() > 0
                    && sb.charAt(sb.length() - 1) > c
                    && lastIndex[sb.charAt(sb.length() - 1) - 'a'] > i) {
                char removed = sb.charAt(sb.length() - 1);
                sb.deleteCharAt(sb.length() - 1);
                inResult[removed - 'a'] = false;
            }

            sb.append(c);
            inResult[c - 'a'] = true;
        }

        return sb.toString();
    }
}