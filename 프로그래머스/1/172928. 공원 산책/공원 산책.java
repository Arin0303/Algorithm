class Solution {
    public int[] solution(String[] park, String[] routes) {

        int[] curr_idx = {0, 0};

        // 1. 시작점 탐색
        for (int i = 0; i < park.length; i++) {
            if (park[i].contains("S")) {
                curr_idx[0] = i;
                curr_idx[1] = park[i].indexOf('S');
                break;
            }
        }

        // 2. 명령어 처리
        for (String route : routes) {
            char direction = route.charAt(0);
            int distance = route.charAt(2) - '0';

            int dr = 0, dc = 0;

            switch (direction) {
                case 'N':
                    dr = -1;
                    break;
                case 'S':
                    dr = 1;
                    break;
                case 'W':
                    dc = -1;
                    break;
                case 'E':
                    dc = 1;
                    break;
            }

            // 임시 좌표 생성
            int[] tmp_idx = curr_idx.clone();

            // 3. 한 칸씩 이동하며 검증
            for (int k = 1; k <= distance; k++) {

                tmp_idx[0] += dr;
                tmp_idx[1] += dc;

                // 공원 범위 검증
                if (tmp_idx[0] < 0 ||
                    tmp_idx[0] >= park.length ||
                    tmp_idx[1] < 0 ||
                    tmp_idx[1] >= park[0].length()) {
                    break;
                }

                // 장애물 검증
                if (park[tmp_idx[0]].charAt(tmp_idx[1]) == 'X') {
                    break;
                }

                // 모든 이동에 성공한 경우
                if (k == distance) {
                    curr_idx = tmp_idx;
                }
            }
        }

        return curr_idx;
    }
}