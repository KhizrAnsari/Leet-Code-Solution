class Solution {
    public int minDeletion(String s, int k) {
        int[]arr = new int[26];
        for(char c:s.toCharArray()){
            arr[c-'0'-49]++;
        }
        Arrays.sort(arr);
        int ans = 0;
        for(int i=25-k;i>-1;i--){
            ans += arr[i];
        }
        return ans;
    }
}