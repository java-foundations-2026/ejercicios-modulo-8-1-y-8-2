package modulo8_1_8_2_actividad14;

public class Actividad14 {
  public static void main(String[] args) {
    
	  java.util.ArrayList<Integer> numbers = new java.util.ArrayList<>();
    
    
    for (int i = 1; i <= 20; i++) numbers.add(i);

    java.util.Iterator<Integer> iterator = numbers.iterator();
    //for (Integer number : numbers) {
    //   if (number % 2 == 0) numbers.remove(number);
    //}
    
    System.out.println("Antes: " + numbers);
    
    while(iterator.hasNext()) {
    	Integer ind = iterator.next();
    	if (ind % 2 == 0) {iterator.remove(); }
    	
    }
    
    System.out.println("Después: " + numbers);
    
  }
}
