package excersises;

public class RecursionFour {

    public static void main(String[] args) {
        int [] one = {5, -3, 6, 1, 9, 4};
        int a = 0;
        System.out.println(findMax(one,a));
    }

    private static int findMax(int[] arr, int index) {

        if (index == arr.length - 1) {
            return arr[index];
        }
        int maxDelResto = findMax(arr, index + 1);

        if (arr[index] > maxDelResto) {
            return arr[index];
        } else {
            return maxDelResto;
        }

    }

}
