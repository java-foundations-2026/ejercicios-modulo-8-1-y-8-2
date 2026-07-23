package modulo8_1_8_2_actividad08;

public class Actividad08 {
  public static void main(String[] args) {
    int[] numbers = {12, 5, 42, -4, 18, 7, 31, 0};
    // TODO: calcula mínimo y máximo.
    int min = numbers[0];
    int max = numbers[0];
    
    for(int i = 0; i < numbers.length; i++) {
    	if(numbers[i] < min) {
    		min = numbers[i];
    	}
    	if(numbers[i] > max) {
    		max = numbers[i];
    	}
    }
    System.out.println("Minimo: "+ min);
	System.out.println("Maximo: "+ max);
  }
}
