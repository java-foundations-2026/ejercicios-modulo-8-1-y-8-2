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
    
    
    //while(iterator.hasNext()) {
    	//System.out.println("Antes: " + iterator.next());
    	       	
    	//}
  
    
    for (Integer number : numbers) {
    	int i= numbers.indexOf(number);
    	if (number % 2 == 0) {
    	  numbers.remove(i);
      }
    }
    System.out.print("Después: " + numbers);
  }
}
