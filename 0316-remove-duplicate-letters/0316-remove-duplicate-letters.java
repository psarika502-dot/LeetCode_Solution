class Solution {
    public String removeDuplicateLetters(String s) {
        int[] last = new int[26];
        boolean[] used = new boolean[26];
        char[] stack = new char[26];
        int top = 0;

        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (used[ch - 'a']) continue;

            while (top > 0 && stack[top - 1] > ch &&
                   last[stack[top - 1] - 'a'] > i) {
                used[stack[top - 1] - 'a'] = false;
                top--;
            }

            stack[top++] = ch;
            used[ch - 'a'] = true;
        }

        return new String(stack, 0, top);
    }
}
