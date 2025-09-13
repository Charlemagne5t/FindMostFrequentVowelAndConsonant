import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxFreqSum(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int maxC = 0;
        int maxV = 0;
        for (char ch : s.toCharArray()) {
            int c = map.getOrDefault(ch, 0);
            c++;
            map.put(ch, c);
            if ("aeiou".indexOf(ch) > -1) {
                maxV = Math.max(maxV, c);
            } else maxC = Math.max(maxC, c);
        }

        return maxC + maxV;
    }
}