class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, 0, target, new ArrayList<>(), result);
        return result;
    }
    private void backtrack(int[] candidates, int idx, int remaining,
                           List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (remaining < 0 || idx == candidates.length) {
            return;
        }

        // 1. Pick candidates[idx] again (unlimited reuse)
        current.add(candidates[idx]);
        backtrack(candidates, idx, remaining - candidates[idx], current, result);
        current.remove(current.size() - 1);

        // 2. Skip candidates[idx] and move to the next index
        backtrack(candidates, idx + 1, remaining, current, result);
    }
}
