
import java.util.*;

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];

        solve(nums, visited, temp, ans);

        return ans;
    }

    public void solve(int[] nums, boolean[] visited,
                      List<Integer> temp,
                      List<List<Integer>> ans) {

        if (temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (!visited[i]) {
                temp.add(nums[i]);
                visited[i] = true;

                solve(nums, visited, temp, ans);

                temp.remove(temp.size() - 1);
                visited[i] = false;
            }
        }
    }
}
