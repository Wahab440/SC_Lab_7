package Task_1;

import java.util.Scanner;

public class SecondElementFinder
{
    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Array must have at least two elements.");
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int largest = arr[0];
        int secondLargest = arr[0];
        int smallest = arr[0];
        int secondSmallest = arr[0];

        for (int i = 0; i < n; i++)
        {
            if (arr[i] > largest)
            {
                largest = arr[i];
            }
            if (arr[i] < smallest)
            {
                smallest = arr[i];
            }
        }

        secondLargest = smallest;
        secondSmallest = largest;

        for (int i = 0; i < n; i++)
        {
            if (arr[i] > secondLargest && arr[i] < largest)
            {
                secondLargest = arr[i];
            }
            if (arr[i] < secondSmallest && arr[i] > smallest)
            {
                secondSmallest = arr[i];
            }
        }

        System.out.println("Second Largest Element: " + secondLargest);
        System.out.println("Second Smallest Element: " + secondSmallest);

        sc.close();
    }
}
