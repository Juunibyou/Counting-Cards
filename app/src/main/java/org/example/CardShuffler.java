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

  //Removal Shuffle
  public int[] removalShuffle(int[] array){
    int n = array.length;
    int[] copy = Arrays.copyOf(array, n);
    int[] shuffled = new int[n];

    int m = n;
    int index = 0;

    while (m > 0){
      int i = rand.nextInt(m);
      shuffled[index++] = copy[i];

      for (int j = i; j < m-1; j++){
        copy[j] = copy[j+1];
      }

      m--;
    }
    return shuffled;
  }

//Fisher-Yates
  public void yatesShuffle(int[] array){
    int m = array.length;

    while (m > 0){
      int i = rand.nextInt(m);
      m--;

      //swap
      int temp = array[m];
      array[m] = array[i];
      array[i] = temp;
    }
  }

  public void print(int[] array){
    System.out.println(Arrays.toString(array));
  }
  
}
