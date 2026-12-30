class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        HashMap<String, Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        String nums[] = new String[n];
        int j = 0;
        for(int i = 0; i < n; i++){
            if(map.get(arr[i]) == 1){
                nums[j] = arr[i];
                j++;
            }
        }
        if(nums[k-1] == null){
            return "";
        }
        return nums[k-1];
        
    }
}