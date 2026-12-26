package Basic_Recursion;

public class SUMOFARRAY {

    static int arraySum(int[] nums, int index) {

        if (index == nums.length) {
            return 0;
        }

        return nums[index] + arraySum(nums, index + 1);
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3};

        System.out.println(arraySum(nums, 0));
    }
}