class Solution {
    public int solution(String s) {
        
        int answer = 0;
        char first = ' ';
        int first_count = 0;
        int rest_count = 0;
        
        for (int i=0; i<s.length(); i++) {
            if (first_count == 0){
              first = s.charAt(i);  
            } 
            if (first == s.charAt(i)){
                first_count++;
            }
            if (first != s.charAt(i)){
                rest_count++;
            }
            if (first_count == rest_count){
                answer++;
                first_count = 0;
                rest_count = 0;
            }
        }
        
        // 마지막 남은 문자열 처리
        if (first_count > 0){
            answer++;
        }
        return answer;
    }
}