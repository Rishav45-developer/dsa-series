public class TwoPointersSolution{
    public static int[] twoSumSorted(int[] nums, int target){
        if (nums == null || nums.length < 2){
            throw new IllegalArgumentException("Array must contains atleast two elements");
        }
        int left = 0;
        int right = nums.length - 1;
        while( left < right){
            int currentSum = nums[left] + nums[right];
            if (currentSum == target){
                return new int[]{left + 1, right + 1};
            }
            else if (currentSum < target){
                left++;
            }
            else{
                right--;
            }
        }
        throw new IllegalArgumentException("No valid pair found for the given target.");
    }
    

    
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int[] result = twoSumSorted(nums, 9);
        System.out.println(result[0] + ", " + result[1]);
    }
}
