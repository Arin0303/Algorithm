class Solution {
    public String solution(int[] numbers, String hand) {
        
        String answer = "";
            
        int[] left_idx = {3,0};
        int[] right_idx = {3,2};

        for (int i: numbers) {
            int row = (i==0) ? 3 : (i-1) / 3;
            int col = (i==0) ? 1 : (i-1) % 3;
            
            int[] target_idx = {row, col};
            
            if (col == 0) {
                left_idx = target_idx;
                answer += "L";
            } else if (col == 2) {
                right_idx = target_idx;
                answer += "R";
            } else {
                int l_distance = Math.abs(left_idx[0]-row) + Math.abs(left_idx[1]-col);
                int r_distance = Math.abs(right_idx[0]-row) + Math.abs(right_idx[1]-col);
                
                if (l_distance < r_distance) {
                    left_idx = target_idx;
                    answer += "L";
                } else if (l_distance > r_distance) {
                    right_idx = target_idx;
                    answer += "R";
                } else {
                    if (hand.equals("right")) {
                        right_idx = target_idx;
                        answer += "R";
                    } else {
                        left_idx = target_idx;
                        answer += "L";
                    }
                }
            }
        }
        return answer;
    }
}