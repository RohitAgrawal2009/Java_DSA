class Solution {
    public int addDigits(int num) {
        // Base Case 
        if (num < 10) {
            return num;
        }
        // sum the digit of current num
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return addDigits(sum);
    }
}