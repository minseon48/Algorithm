class Solution {
    public String solution(String new_id) {
        String answer = new_id.toLowerCase();
        
        answer = answer.replaceAll("[^a-z0-9-_.]","");
        
        while(answer.contains("..")){
            answer = answer.replace("..",".");
        }
        
        
        while(!answer.isEmpty() && answer.charAt(0) == '.'){
            answer = answer.substring(1);
        }//앞에 .이 여러개일 수도 있기에 while문 사용하여 없을 때까지 반복 확인
        
        while(!answer.isEmpty() && answer.charAt(answer.length()-1) == '.'){
            answer = answer.substring(0, answer.length()-1);
        }
       

        if(answer.isEmpty()){
            answer = "a";
        }
        
            
        if(answer.length() >=16){
            answer = answer.substring(0,15);
            
            if(answer.charAt(answer.length()-1) == '.'){
                answer = answer.substring(0, answer.length()-1);
            }
        }
        
       
        if(answer.length() <= 2){
            
            while(answer.length() < 3){
                answer += answer.charAt(answer.length()-1);
            }
        }
        
        return answer;
    }
}