class Solution {
    public int solution(int[][] sizes) {
        int max_w = 0;
        int max_h = 0;
        
        for(int[] card : sizes){
            int longer = Math.max(card[0],card[1]);//제일 긴 변 구하기
            int shorter = Math.min(card[0], card[1]);//제일 짧은 변 구하기
            
            max_w = Math.max(max_w, longer);
            max_h = Math.max(max_h, shorter);//짧은 변 사이에서 max값을 구해야 함
        }
        
        return max_w * max_h;
    }
}