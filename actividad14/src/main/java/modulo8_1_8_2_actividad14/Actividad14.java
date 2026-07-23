package modulo8_1_8_2_actividad14;

import java.util.Iterator;

public class Actividad14 {
  public static void main(String[] args) {
    java.util.ArrayList<Integer> numbers = new java.util.ArrayList<>();
    for (int i = 1; i <= 20; i++) {
    	numbers.add(i);
    }
    System.out.println("Antes: " + numbers);
    Iterator<Integer> iterator = numbers.iterator();
    while(iterator.hasNext()) {
    	int number = iterator.next();
    	
    	 if(number % 2 == 0) {
    	  iterator.remove();
    	 }
    }
	 System.out.println("Despues: " + numbers);

   
  }
}
