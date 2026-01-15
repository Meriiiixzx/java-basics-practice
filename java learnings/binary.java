import java.util.Scanner;

public class binary {
        public static int binarysearch(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid] == target) {
            return mid;
        } else if (array[mid] < target) {
            left = mid + 1;
        } else {
            right = mid - 1;
        }
    }
    
    return -1;
}
    public static void main(String[] args) {
        int[] number = {2, 4, 7, 10, 14, 18, 21, 27, 31, 35, 40};
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter number to search: ");
        int target = scanner.nextInt();
        int result = binarysearch(number, target);

        if (result == -1) {
            System.out.println("Number not found in array.");
        } else {
            System.out.println("Number found at index: " + result);
        }
        
        scanner.close();
    }
}