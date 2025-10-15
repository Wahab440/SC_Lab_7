package Task_4;

import java.util.ArrayList;

public class CodeExamination
{
    public static void main(String[] args)
    {

        String[] fruits = {"Apple", "Banana", "Cherry", "Mango"};
        System.out.println("Array elements using for loop:");
        for (int i = 0; i < fruits.length; i++)
        {
            System.out.println("Index " + i + ": " + fruits[i]);
        }

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(10);
        numbers.add(15);
        numbers.add(20);

        System.out.println("\nArrayList elements using for loop:");
        for (int i = 0; i < numbers.size(); i++)
        {
            System.out.println("Index " + i + ": " + numbers.get(i));
        }

        System.out.println("\nArrayList elements using while loop:");
        int i = 0;
        while (i < numbers.size())
        {
            System.out.println(numbers.get(i));
            i++;
        }

        int sum = 0;
        i = 0;
        while (i < numbers.size())
        {
            sum += numbers.get(i);
            i++;
        }
        System.out.println("\nSum of all elements: " + sum);
    }
}
