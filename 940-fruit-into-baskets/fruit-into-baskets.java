import java.util.HashMap;

class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> hs = new HashMap<>();
        int left = 0;
        int maxFruits = 0;
        
        for (int right = 0; right < fruits.length; right++) {
            int num = fruits[right];
            hs.put(num, hs.getOrDefault(num, 0) + 1);

        
            while (hs.size() > 2) {
                int leftFruit = fruits[left];
                hs.put(leftFruit, hs.get(leftFruit) - 1);
                if (hs.get(leftFruit) == 0) {
                    hs.remove(leftFruit);
                }
                left++;
            }

          
            maxFruits = Math.max(maxFruits, right - left + 1);
        }

      
        return maxFruits;
    }
}
