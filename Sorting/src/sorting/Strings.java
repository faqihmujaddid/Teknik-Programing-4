package sorting;

import java.util.Scanner;

public class Strings
{
    public static void main(String[] args)
    {
        String[] list;
        int size;

        Scanner scan = new Scanner(System.in);

        System.out.print("How many strings? ");
        size = scan.nextInt();

        list = new String[size];

        System.out.println("Enter the strings:");

        for(int i=0; i<size; i++)
            list[i] = scan.next();

        Sorting.insertionSort(list);

        System.out.println("\nSorted strings:");

        for(String s : list)
            System.out.println(s);
    }
}