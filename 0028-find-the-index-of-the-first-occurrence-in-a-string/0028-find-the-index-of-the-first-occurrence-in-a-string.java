class Solution {
    public int strStr(String haystack, String needle) {

       
        for(int i=0; i<=haystack.length() - needle.length(); i++){
            if(isin(haystack,needle,i)){
                return i;
            }
        }

        return -1;


        
    }

    private boolean isin(String s1, String s2,int start){
        int cnt = 0;

        for(int i=0; i<s2.length(); i++){
            if(s1.charAt(start + i) == s2.charAt(i)){
                cnt++;
            }
        }

        return s2.length() == cnt;
    }
}