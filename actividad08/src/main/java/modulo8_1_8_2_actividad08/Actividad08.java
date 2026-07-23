package modulo8_1_8_2_actividad08;

public class Actividad08 {
  public static void main(String[] args) {
    int[] numbers = {12, 5, 42, -4, 18, 7, 31, 0};
    // TODO: calcula mínimo y máximo.
    int min = numbers[0];
	int max = numbers[0];
    
	for (Integer i : numbers) {
    	if (i < min) {
    		min = i;
    		
    	}  
    	if (i > max) {
    		max = i;
    		
    	}
    }
	System.out.println("Mínimo: " + min);
	System.out.println("Máximo: " + max);
  }
}
