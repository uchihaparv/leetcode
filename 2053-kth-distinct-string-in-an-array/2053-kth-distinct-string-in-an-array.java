class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();

        for(String c : arr)map.put(c, map.getOrDefault(c,0)+1);
        int cnt = 0;
        for(int i = 0 ;i<arr.length; i++){
            if(map.get(arr[i]) == 1)cnt++;
            if(cnt == k && map.get(arr[i]) == 1)return arr[i];
            
        }

        return "";
    }
}