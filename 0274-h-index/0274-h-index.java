class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        Arrays.sort(citations);
        int res = 0;
        int l = 0;
        int r = n-1;
        while(l < r){
            int temp = citations[l];
            citations[l] = citations[r];
            citations[r] = temp;
            l++;
            r--;
        }
      

        for(int i = 0; i < n; i++){
            if(citations[i] >= i+1){
                res = i+1;
            }else{
                break;
            }
        }
        return res;
        
    }
}