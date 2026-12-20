class Solution {
    public long subArrayRanges(int[] nums) {
         long answer = 0;

    for (int left = 0; left < nums.length; ++left) {
        int minVal = nums[left];
        int maxVal = nums[left];

        for (int right = left; right < nums.length; ++right) {
            if (nums[right] < minVal) minVal = nums[right];
            if (nums[right] > maxVal) maxVal = nums[right];
            answer += (long)maxVal - (long)minVal;
        }
    }

    return answer;
    }
}