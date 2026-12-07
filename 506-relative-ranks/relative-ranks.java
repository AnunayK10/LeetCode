class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        int maxScore = 0;
        for (int s : score) {
            if (s > maxScore) {
                maxScore = s;
            }
        }

        // Map each score -> (original index + 1) so 0 means unused
        int[] scoreToIndex = new int[maxScore + 1];
        for (int i = 0; i < n; i++) {
            scoreToIndex[score[i]] = i + 1;
        }

        String[] answer = new String[n];
        int rank = 1;

        for (int s = maxScore; s >= 0 && rank <= n; s--) {
            if (scoreToIndex[s] != 0) {
                int idx = scoreToIndex[s] - 1;
                if (rank == 1) {
                    answer[idx] = "Gold Medal";
                } else if (rank == 2) {
                    answer[idx] = "Silver Medal";
                } else if (rank == 3) {
                    answer[idx] = "Bronze Medal";
                } else {
                    answer[idx] = String.valueOf(rank);
                }
                rank++;
            }
        }

        return answer;
    }
}