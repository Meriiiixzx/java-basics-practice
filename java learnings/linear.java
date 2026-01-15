public class linear {
  public static int linearsearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; 
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50, 60,};
        int target = 40;

        int result = linearsearch(numbers, target);

        if (result == -1) {
            System.out.println("Element " + target + " not found.");
        }else {
            System.out.println("Element " + target + " found at index " + result);
        }
    }
}