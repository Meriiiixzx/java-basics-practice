public class Gallardo {

    public static int linearSearch(int[] arr, int target) { 
        
        for (int i = 0; i < arr.length; i++) {
        
            if (arr[i] == target) {
                return i; 
            }
        }
        return -1; 
    }

    public static void main(String[] args) {
        
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        int target = 6;
        int result = linearSearch(numbers, target);

        if (result == -1) {
            System.out.println("Element " + target + " does not exist.");
        } else {
            System.out.println("Element " + target + " is at index " + result);
        }
    }
}
