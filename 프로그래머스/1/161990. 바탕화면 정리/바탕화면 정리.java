class Solution {
    public int[] solution(String[] wallpaper) {
        
        int rdx = 0, rdy = 0;
        int lux = 0, luy = 0;
        
        boolean start = false;
        
        for (int i=0; i<wallpaper.length; i++) {
            for (int j=0; j<wallpaper[0].length(); j++) {
               if (wallpaper[i].charAt(j) == '#') {
                   if (!start) {
                       rdx = i;
                       rdy = j;
                       lux = i + 1;
                       luy = j + 1;
                       
                       start = true;
                   }
                   else {
                       if (i < rdx) rdx = i;
                       if (j < rdy) rdy = j;
                       if (i + 1 > lux) lux = i + 1;
                       if (j + 1 > luy) luy = j + 1;
                   }
               }
            }
        }
        
        int[] answer = {0,0,0,0};
        answer[0] = rdx;
        answer[1] = rdy;
        answer[2] = lux;
        answer[3] = luy;
        
        return answer;
    }
}