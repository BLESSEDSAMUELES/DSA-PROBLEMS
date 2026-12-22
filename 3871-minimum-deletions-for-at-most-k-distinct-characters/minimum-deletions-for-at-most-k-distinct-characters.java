class Solution {
    public int minDeletion(String s, int k) {
        int[] frequency = new int[26];
        for(char c : s.toCharArray()){
            frequency[c-'a']++;
        }
        Arrays.sort(frequency);
        int del=0;
        int dis=0;
        for(int i: frequency){
            if(i>0){
                dis++;
            }
        }
        for(int i=0;i<26&& dis>k;i++){
            if(frequency[i]>0){
                del+=frequency[i];
                dis--;
            }
        }
        return del;
    }
}