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
        System.out.println("----------------------------------");

        //NAIVE
        long startNaive = System.nanoTime();
        int[] naive = cardShuffler.naiveShuffle(arr);
        long endNaive = System.nanoTime();

        System.out.println("Naive Shuffled: " + Arrays.toString(naive));
        System.out.println("Naive Time (ns): " + (endNaive - startNaive));

        //REMOVAL
        long startRemoval = System.nanoTime();
        int[] removal = cardShuffler.removalShuffle(arr);
        long endRemoval = System.nanoTime();

        System.out.println("Removal Shuffled: " + Arrays.toString(removal));
        System.out.println("Removal Time (ns): " + (endRemoval - startRemoval));

        //FisherYates
        long startYates = System.nanoTime();
        int[] copy = Arrays.copyOf(arr, arr.length);
        long endYates = System.nanoTime();

        cardShuffler.yatesShuffle(copy);
        System.out.println("Fisher-Yates Shuffled: " + Arrays.toString(copy));
        System.out.println("Fisher-Yates Time (ns): " + (endYates - startYates));

        System.out.println("---------------NEXT---------------");
      }


    }
}
