class Solution {
    public int minStartValue(int[] nums) {
        int startValue = 1;
        while (true) {
            int sum = startValue;
            boolean valid = true;
            for (int i = 0; i < nums.length; i++) {
                sum = sum + nums[i];
                if (sum < 1) {
                    valid = false;
                    break;
                }

            }
            if (valid){
                 return startValue;
            }
               
            startValue++;
        }

    }
}