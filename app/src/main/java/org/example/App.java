package org.example;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
      CardShuffler cardShuffler = new CardShuffler();
      
      int[][] arrTest = {{1,2,3,4,5},
                        {1,2,3,4,5,6,7,8},
                        {1,2,3,4,5,6,7,8,9,10,11},
                        {1,2,3,4,5,6,7,8,9,10,11,12,13,14},
                        {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20}};

      for (int i = 0; i < arrTest.length; i++){
        int[] arr = arrTest[i];
        System.out.println("Original array: " + Arrays.toString(arr));

        //NAIVE
        int[] naive = cardShuffler.naiveShuffle(arr);
        System.out.println("Naive Shuffled: " + Arrays.toString(naive));

        //REMOVAL
        int[] removal = cardShuffler.removalShuffle(arr);
        System.out.println("Removal Shuffled: " + Arrays.toString(removal));

        //FisherYates
        int[] copy = Arrays.copyOf(arr, arr.length);
        cardShuffler.yatesShuffle(copy);
        System.out.println("Fisher-Yates Shuffled: " + Arrays.toString(copy));

        System.out.println("-----------------------------------");
      }


    }
}
