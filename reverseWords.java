//151
class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        String[] ans = s.split("\\s+");
        int start = 0;
        int end = ans.length-1;

        while(start < end){
            String temp = ans[start];
            ans[start] = ans[end];
            ans[end] = temp;
            start++;
            end--;
        }
        return String.join(" ",ans);
    }
}
