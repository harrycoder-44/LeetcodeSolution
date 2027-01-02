class Solution {
    public int secondHighest(String s) {

        int largest = -1;                    
        int sclargest = -1;

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int n = ch - '0';            

                if(n > largest){
                    sclargest = largest;     
                    largest = n;
                }
                else if(n > sclargest && n < largest){
                    sclargest = n;
                }
            }
        }

        return sclargest;
        
    }
}