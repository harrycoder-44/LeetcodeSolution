class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()){

            map.put(c,map.getOrDefault(c,0)+1);

        }

        int cnt = 0; int snt = 0;

        for(Map.Entry<Character, Integer> entry : map.entrySet()) {

            if(entry.getValue() >= 2){
                cnt += entry.getValue() / 2;
            }

            if(entry.getValue() % 2 == 1 && snt == 0){
                snt++;
            }

        }

        return cnt * 2 + snt;
    }
}