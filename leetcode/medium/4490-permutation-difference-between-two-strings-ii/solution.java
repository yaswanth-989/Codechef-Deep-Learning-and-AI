class Solution {
    public long findPermutationDifference(String s, String t) {
        int [][] po = new int[26][s.length()];
        int [] size = new int[26];
        int us[] = new int[26];
        for(int i =0;i<t.length();i++){
            int c = t.charAt(i) - 'a';
            po[c][size[c]++]=i;
        }
        long answer =0;
        for(int i =0;i<s.length();i++){
            int c = s.charAt(i)-'a';
            int j =po[c][us[c]++];
            answer = answer+Math.abs(i-j);
        }
        return answer;
    }
}