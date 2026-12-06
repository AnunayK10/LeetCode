import java.util.*;

class Solution {
    // Row mapping for 'a' through 'z':
    // Row 1: q w e r t y u i o p
    // Row 2: a s d f g h j k l
    // Row 3: z x c v b n m
    private static final int[] ROW_MAP = {
        2, 3, 3, 2, 1, 2, 2, 2, 1, 2, 2, 2, 3,
        3, 1, 1, 1, 1, 2, 1, 1, 3, 1, 3, 1, 3
    };

    public String[] findWords(String[] words) {
        List<String> validWords = new ArrayList<>();

        for (String word : words) {
            if (isSingleRow(word)) {
                validWords.add(word);
            }
        }

        return validWords.toArray(new String[0]);
    }

    private boolean isSingleRow(String word) {
        int targetRow = ROW_MAP[Character.toLowerCase(word.charAt(0)) - 'a'];

        for (int i = 1; i < word.length(); i++) {
            int currentRow = ROW_MAP[Character.toLowerCase(word.charAt(i)) - 'a'];
            if (currentRow != targetRow) {
                return false;
            }
        }

        return true;
    }
}