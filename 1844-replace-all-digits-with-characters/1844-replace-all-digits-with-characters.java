class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            if(i % 2 == 1){
                int asc = s.charAt(i-1) + (s.charAt(i) - '0');
                char character = (char) asc;
                sb.append(character);
            }else{
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
        
    }
}