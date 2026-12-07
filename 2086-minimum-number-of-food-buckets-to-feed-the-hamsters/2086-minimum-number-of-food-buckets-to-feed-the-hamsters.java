class Solution {
    public int minimumBuckets(String hamsters) {
        int res = 0;
        char[] h = hamsters.toCharArray();
        for (int i = 0; i < h.length; i++) {
            if (h[i] == 'H') {
                if (i > 0 && h[i - 1] == 'D') continue;
                if (i + 1 < h.length && h[i + 1] == '.') {
                    h[i + 1] = 'D';
                    res++;
                } else if (i > 0 && h[i - 1] == '.') {
                    h[i - 1] = 'D';
                    res++;
                } else {
                    return -1;
                }
            }
        }
        return res;
    }
}
