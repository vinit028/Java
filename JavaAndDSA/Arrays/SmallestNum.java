public class SmallestNum {
    
    public static int small(int nums[]){
        int small = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < small) {
                small = nums[i];
            }
        }
        return small;
    }

    public static void main(String[] args) {
        int nums[] = {2, 5, 4, 3, 8, 1};
        System.out.println("Smallest value is " + small(nums));
    }
}