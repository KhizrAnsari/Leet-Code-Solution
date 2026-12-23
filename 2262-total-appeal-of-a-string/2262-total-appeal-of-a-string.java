class Solution {
    public long appealSum(String s) {
        int[] prev= new int[26];
        Arrays.fill(prev,-1);
        int n=s.length();
        long res=0,curr=0;
        for(int i=0;i<n;i++){
            int c= s.charAt(i)-'a';
            curr+=(i-prev[c]);
            prev[c]=i;
            res+=curr;
        }
        return res;
    }
}