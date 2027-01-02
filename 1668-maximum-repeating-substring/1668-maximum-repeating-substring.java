class Solution {
    public int maxRepeating(String s, String word) {

        int n = s.length();
        int k = word.length();

        int cnt = 0;

        for(int i=0; i<n; i++){
            int cur = 0;
            while(isSubseq(word,s,i + cur*k)){   
                cur++;
            }
            cnt = Math.max(cnt, cur);            
        }

        return cnt;
        
    }

    private boolean isSubseq(String word,String s,int r){

        if(r + word.length() > s.length()) return false;   

        StringBuilder sb = new StringBuilder();            

        for(int i=r; i<r+word.length(); i++){              
            sb.append(s.charAt(i));
        }

        return sb.toString().equals(word);                 
    }
}