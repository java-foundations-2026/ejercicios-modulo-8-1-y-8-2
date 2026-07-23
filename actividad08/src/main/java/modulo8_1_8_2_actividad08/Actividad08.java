package modulo8_1_8_2_actividad08;

public class Actividad08 {
  public static void main(String[] args) {
    int[] numbers = {12, 5, 42, -4, 18, 7, 31, 0};
    int minimo = numbers[0];
    int maximo = numbers[0];
    for (int i = 0; i < numbers.length; i++) {
    	if (minimo > numbers[i]) {
    		minimo = numbers[i];
    	}
    	else if (maximo < numbers[i]) {
    		maximo = numbers[i];
    	}
    }
    System.out.println("Mínimo: " + minimo);
    System.out.println("Mínimo: " + maximo);
    
    // TODO: calcula mínimo y máximo.
  }
}
