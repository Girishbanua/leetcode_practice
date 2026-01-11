public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = { 99, 98, 999, 12 };
        int result = secondLargest(arr);

        if (result != -1)
            System.out.println("The second higest number in the list is " + secondLargest(arr));
        else
            System.out.println("There is no second highest element in the given list");
    }

    public static int secondLargest(int[] num) {
        int largest = Integer.MIN_VALUE;
        int second_largest = Integer.MIN_VALUE;

        for (int n : num) {
            if (n > largest) {
                second_largest = largest;
                largest = n;
            } else if (n > second_largest && n != largest) {
                second_largest = n;
            }
        }
        return second_largest == Integer.MIN_VALUE ? -1 : second_largest;
    }
}
