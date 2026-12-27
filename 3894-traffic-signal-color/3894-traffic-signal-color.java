class Solution {
    public String trafficSignal(int timer) {
        String s = "Green";
        String s1 = "Orange";
        String s2 = "Red";
        String s3 = "Invalid";
        if(timer ==0){
            return s;
        }else if(timer == 30){
            return s1;
        }else if(timer > 30 && timer <= 90 ){
            return s2;
        }else{
            return s3;
        }
        
    }
}