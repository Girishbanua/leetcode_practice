public class LargestNum {

    public static void main(String[] args) {
        int[] arr = { 10 };
        System.out.println("The largest number in the arra is " + largest(arr));
    }

    public static int largest(int[] nums) {
        int largest = nums[0];

        for (int n : nums) {
            if (n > largest) {
                largest = n;
            }
        }
        return largest;
    }
}
