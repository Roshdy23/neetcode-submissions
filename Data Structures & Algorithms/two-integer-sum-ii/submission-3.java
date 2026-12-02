class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        int left = 0;
        int []ans = new int [2];
        for(int i = numbers.length - 1 ; i >= 0; i--) {
            while(left < i && numbers[left] + numbers[i] <= target) {
                if(numbers[left] + numbers[i] == target) {
                    ans[0] = left + 1;
                    ans[1] = i + 1;
                }
                left++;
            }

        }
        return ans;
    }
}
