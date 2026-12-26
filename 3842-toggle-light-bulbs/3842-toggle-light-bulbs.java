class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        Map<Integer,Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();

        for(int bulb : bulbs){
            map.put(bulb, map.getOrDefault(bulb,0)+1);   
        }

        for(int bulb : map.keySet()){                    
            if(map.get(bulb) % 2 == 1){                  
                ans.add(bulb);
            }
        }

        Collections.sort(ans);

        return ans;
    }
}