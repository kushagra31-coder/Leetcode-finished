// 78. Subsets — Medium
// Pattern: backtracking (include / exclude each element)
// Time: O(2^n * n) (2^n subsets, each copied), Space: O(n) recursion depth (+ output)
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int index, List<Integer> current,
                           List<List<Integer>> result) {
        if (index == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        // Exclude nums[index].
        backtrack(nums, index + 1, current, result);
        // Include nums[index].
        current.add(nums[index]);
        backtrack(nums, index + 1, current, result);
        current.remove(current.size() - 1);
    }
}
