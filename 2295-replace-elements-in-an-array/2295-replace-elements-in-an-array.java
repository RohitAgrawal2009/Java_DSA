class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int[] pos = new int[1000001];

        for (int i = 0; i < n; i++) {
            pos[nums[i]] = i;
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = pos[oldVal];
            nums[idx] = newVal;
            pos[newVal] = idx;
        }
        return nums;
    }
}