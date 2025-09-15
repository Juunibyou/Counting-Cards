package org.example;

import java.util.Random;
import java.util.Arrays;

public class CardShuffler {

  static Random rand = new Random();

//Naive Shuffle
  public int[] naiveShuffle(int[] array){
    int n = array.length;
    int[] copy = new int[n];
    boolean[]used = new boolean[n];
    int count = 0;

    while (count < n){
      int i = rand.nextInt(n);
      if (!used[i]){
        copy[count] = array[i];
        used[i] = true;
        count++;
      }
    }
    return copy;
  }

  
}
