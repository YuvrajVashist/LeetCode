class Solution {
    boolean isSame(int[]freq,int[]windFreq){
        for(int i = 0;i<26;i++){
            if(freq[i] != windFreq[i]){
                return false;
            }
        }
        return true;
    }
    public boolean checkInclusion(String s1, String s2) {
        // make freq array to store the occurance of characters
        int []freq = new int[26];
        for(int i = 0;i<s1.length();i++){
            freq[s1.charAt(i)-'a']++;
        }

        // search s1 permutation in s2
        int windowsize = s1.length();

        for(int i = 0;i<s2.length();i++){
            int windowIdx = 0;
            int curr = i;
            int []windFreq = new int[26];
            while(windowIdx < s1.length() && curr < s2.length()){
                windFreq[s2.charAt(curr)-'a']++;
                windowIdx++;
                curr++;
            }

            if(isSame(freq,windFreq)){
                return true;
            }
        }
        return false;
    }
}