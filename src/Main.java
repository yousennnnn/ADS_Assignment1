public class Main {

    // Time Complexity: O(n)
    // Explanation: The function calls itself n times until it reaches 0.
    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    // Time Complexity: O(n)
    // Explanation: The function processes each element of the array once.
    public static int sumArray(int[] arr, int index) {
        if (index == arr.length) {
            return 0;
        }
        return arr[index] + sumArray(arr, index + 1);
    }

    // Time Complexity: O(2^n)
    // Explanation: Each call branches into two recursive calls,
    // Leading to exponential growth in the number of operations.
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Time Complexity: O(n)
    // Explanation: The function processes each character once.
    public static String reverseString(String str) {
        if (str.isEmpty()) {
            return str;
        }
        return reverseString(str.substring(1)) + str.charAt(0);
    }

    //Task 1

    //public static void main(String[] args) {
        //System.out.println(factorial(5)); // should be 120

    //Task 2

    //public static void main(String[] args) {
        //int[] numbers = {1, 2, 3, 4, 5};
        //System.out.println(sumArray(numbers, 0)); // expected 15

    //Task 3

    //public static void main(String[] args) {
        //  System.out.println(fibonacci(6)); // expected 8

    //Task 4

    //public static void main(String[] args) {
        //System.out.println(reverseString("hello")); // expected "olleh"

    /*
THEORETICAL QUESTIONS
1) What is recursion?
Recursion is a programming technique where a function calls itself
to solve smaller instances of the same problem.
2) What is Big-O notation?
Big-O notation is used to describe the time complexity of an algorithm,
showing how its running time grows as the input size increases.
    */


    }
}