package com.pluralsight.Week3.Exercises;

import java.util.ArrayList;

/**
 * ## List of friends
 * - Create a new list with 5 friends
 * - Add a new friend
 * - Remove the friend on index 2
 * - Loop through all the friends and print the value
 *
 * ## List of numbers
 * - Create a new list with 10 numbers
 * - Calculate the sum of all the numbers in the list using a loop
 * - Alter the values in the list by multiplying all the numbers by 2
 * - Print the new values
 */
public class ListMiniExercise {
    public static void main(String[] args) {
        ArrayList<String> friends = new ArrayList<String>();
        friends.add("John");
        friends.add("Jane");
        friends.add("Joe");
        friends.add("Josh");
        friends.add("Jenver");
        friends.remove(2);

        System.out.println(friends);

        for(String friend : friends){
            System.out.println(friend);
        }

        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(6);
        numbers.add(7);
        numbers.add(8);
        numbers.add(9);
        numbers.add(10);

        System.out.println(numbers);

        // Calculate the sum of all the numbers in the list using a loop
        int sum = 0;
        for(int i=0 ;i<numbers.size();i++){
            sum += numbers.get(i);
//            System.out.println(sum);
        }
        System.out.println(sum);

        // Alter the values in the list by multiplying all the numbers by 2
        for (int i=0 ;i<numbers.size();i++){
            numbers.set(i,numbers.get(i)*2);
        }
        System.out.println(numbers);

    }
}
