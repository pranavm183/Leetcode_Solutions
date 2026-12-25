import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        
        // Start with the empty subset
        result.add(new ArrayList<>());
        
        // For every number in the input array
        for (int num : nums) {
            int currentSize = result.size();
            
            // Add the current number to all existing subsets
            for (int i = 0; i < currentSize; i++) {
                List<Integer> newSubset = new ArrayList<>(result.get(i));
                newSubset.add(num);
                result.add(newSubset);
            }
        }
        
        return result;
    }
}
