class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character ,Integer> sc=new HashMap<>();
        HashMap<Character ,Integer> tc=new HashMap<>();
        for(int i=0;i<s.length();i++){
            sc.put(s.charAt(i),1+sc.getOrDefault(s.charAt(i),0));
            tc.put(t.charAt(i),1+tc.getOrDefault(t.charAt(i),0));
        }
        if(sc.equals(tc)){
            return true;
        }
        return false;
    }
}