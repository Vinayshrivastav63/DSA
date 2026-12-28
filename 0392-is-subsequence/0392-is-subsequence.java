class Solution {
    public boolean isSubsequence(String s, String t) {
        int s1 = 0;
        int t1 = 0;
        int n1 = s.length();
        int n2 = t.length();
        while(s1 < n1 && t1 < n2){
            if(s.charAt(s1) == t.charAt(t1)){
                s1++;
            }
            t1++;

        }
        return s1 == n1;
        
    }
}