package trigonometrylab6;

public class ArrayIntroLab {
    public static void main(String[] args) {
        
        // task 1: declare and initialize an array of 5 integers 
        // choosing numbers: 12, 45, 7, 23, 9
        int[] numbers = {12, 45, 7, 23, 9};

        // task 2: print all elements using a for loop [cite: 30, 31]
        System.out.println("--- output using for loop ---");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("element at index " + i + ": " + numbers[i]);
        }

        // task 3: print all elements using a while loop [cite: 30, 32]
        System.out.println("\n--- output using while loop ---");
        int j = 0;
        while (j < numbers.length) {
            System.out.println("element at index " + j + ": " + numbers[j]);
            j++;
        }

        // task 4: print all elements using a do-while loop [cite: 30, 33]
        System.out.println("\n--- output using do-while loop ---");
        int k = 0;
        do {
            System.out.println("element at index " + k + ": " + numbers[k]);
            k++;
        } while (k < numbers.length);

        // task 5: print the sum of all elements 
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        System.out.println("\nsum of all elements: " + sum);

        // task 6: print the largest element in the array 
        int max = numbers[0]; // assume first is largest initially
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("largest element: " + max);

        
        // task 7: print the array in reverse order 
        System.out.println("\narray in reverse order:");
        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }
}
