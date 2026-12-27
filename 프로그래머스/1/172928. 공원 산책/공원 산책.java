import java.util.Arrays;

class Solution {
    public int[] solution(String[] park, String[] routes) {
        int[] robot = new int[2];
        
        /*
        1. 로봇 시작 지점 지정
        2. 로봇 좌표 이동 전 검증(1.공원을 벗어나는지 2. 장애물이 있는지)
        3. 검증 미통과시 다시 다음 좌표 대상 검증
        4. 검증 통과시 로봇 좌표 이동
        5. 이동할 좌표를 모두 처리했으면 현재 로봇 좌표값 반환     
        */
        
        // 로봇 시작 좌표
        int sr=0, sc=0;
        
        for (int i=0; i<park.length; i++) {
            if (park[i].contains("S")) {
                sr = i; 
                sc = park[i].indexOf('S');
            }
        }
        
        robot[0] = sr;
        robot[1] = sc;
        
        for (int i=0; i<routes.length; i++) {
            String[] curr = routes[i].split(" ");
            int distance = Integer.parseInt(curr[1]);
            
            int[] tmp = {};
            tmp = Arrays.copyOf(robot, robot.length);
            boolean valid = true;
            
            // 한 칸씩 이동하면서 검증
            for (int j=0; j<distance; j++) {
                if(curr[0].equals("E"))  tmp[1]++;
                else if(curr[0].equals("W")) tmp[1]--;
                else if(curr[0].equals("S")) tmp[0]++;
                else if(curr[0].equals("N")) tmp[0]--;
                
                // 공원 범위 검사
                if(tmp[0] <= -1 || tmp[0] >= park.length 
                   || tmp[1] <= -1 || tmp[1] >= park[0].length()){
                    valid = false;
                    break;
                }
                
                // 장애물 검사
                if(park[tmp[0]].charAt(tmp[1]) == 'X') {
                    valid = false;
                    break;
                }
            }
            
 
            if(valid) {
                robot[0] = tmp[0];
                robot[1] = tmp[1];  
            }
        }
        
        
        return robot;
    }
}