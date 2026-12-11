class Solution {
    public static void findCombination(int idx, int target, List<List<Integer>> ans, List<Integer> ds,
            int[] candidates) {

        if (target == 0) {
            ans.add(new ArrayList<>(ds));
            return;
        }

        for (int i = idx; i < candidates.length; i++) {
            //first choise of ele 
            if (i > idx && candidates[i] == candidates[i - 1]) {
                continue;
            }

            // at point where pick ele becomes larger than targte ele --> go for next ele to find combinatio
            if (candidates[i] > target) {
                break;
            }
            ds.add(candidates[i]);
            findCombination(i + 1, target - candidates[i], ans, ds, candidates);
            ds.remove(ds.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        findCombination(0, target, ans, new ArrayList<>(), candidates);
        return ans;
    }
}