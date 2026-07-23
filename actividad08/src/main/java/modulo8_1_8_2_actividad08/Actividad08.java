package modulo8_1_8_2_actividad08;

import java.util.Arrays;

public class Actividad08 {
  public static void main(String[] args) {
    int[] numbers = {12, 5, 42, -4, 18, 7, 31, 0};
    // TODO: calcula mínimo y máximo.
    
    Arrays.sort(numbers);
     			
    	
    System.out.println("Mínimo: " + numbers[0]);
	System.out.println("Máximo: " + numbers[7]);
  }
}
