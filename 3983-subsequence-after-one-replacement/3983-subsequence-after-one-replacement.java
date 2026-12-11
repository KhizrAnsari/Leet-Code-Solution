class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i = 0;
        int j = 0;
        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        Arrays.fill(left, m);
        while(i<n && j <m){
            if(s.charAt(i) == t.charAt(j)) {
                left[i] = j;
                i++;
            }
            j++;
        }

        if(i == n) return true;

        j = m- 1;
int nextStart = m;
        for(int k = n-1;k>= 0;k--){
            int prevEnd = (k == 0) ? -1 : left[k-1];

            if(prevEnd +1 < nextStart) return true;

            while(j >= 0 && s.charAt(k) != t.charAt(j)){
                j--;
            }
            if(j < 0) break; 
            nextStart = j;
            
            j--;
        }
        return false;
    }
}