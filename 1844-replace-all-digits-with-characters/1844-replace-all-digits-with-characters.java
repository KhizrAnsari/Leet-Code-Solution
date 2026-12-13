class Solution {
    public String replaceDigits(String s) {
        StringBuilder res =new StringBuilder();
        for(int i=0;i<s.length();i++) {
            if(i%2!=0) {
                res.append((char)(s.charAt(i-1)+s.charAt(i)-'0'));
            }
            else{
                res.append(s.charAt(i));
            }
        }
        return res.toString();
    }
}