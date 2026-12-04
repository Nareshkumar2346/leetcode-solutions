
import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Calculate frequency
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Convert HashMap entries into a list
        List<Map.Entry<Integer, Integer>> fre =
                new ArrayList<>(map.entrySet());

        // Step 3: Sort by frequency in descending order
        fre.sort((a, b) -> b.getValue() - a.getValue());

        // Step 4: Store top k frequent elements
        int[] fu = new int[k];

        for (int i = 0; i < k; i++) {
            fu[i] = fre.get(i).getKey();
        }

        return fu;
    }
}
