class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length();
        int count = 0;
        for(int i = 0; i < k; i++){
            if(s.charAt(i) == 'a' ||s.charAt(i) == 'e' ||s.charAt(i) == 'i' ||s.charAt(i) == 'o' ||s.charAt(i) == 'u' ){
                count++;
            }
  

        }
        int max = count;
        for(int i = k; i < n; i++){
            
            if(s.charAt(i) == 'a' ||s.charAt(i) == 'e' ||s.charAt(i) == 'i' ||s.charAt(i) == 'o' ||s.charAt(i) == 'u' ){
                count++;
            }
            int j = i-k;
            if(s.charAt(j) == 'a' ||s.charAt(j) == 'e' ||s.charAt(j) == 'i' ||s.charAt(j) == 'o' ||s.charAt(j) == 'u' ){
                count--;
            }
            
            max = Math.max(max, count);
            

        }
        return max;
        
    }
}