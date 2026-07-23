package modulo8_1_8_2_actividad13;

public class Actividad13 {
  public static void main(String[] args) {
    java.util.ArrayList<String> names =
        new java.util.ArrayList<>(java.util.List.of("Ana", "Bob", "Carla"));
    
    java.util.Iterator iterator = names.iterator();
    java.util.ListIterator listiterator = names.listIterator();
    
    String str = "";
    for (String str2 : names) {
    	str += str2 + " ";
    }
    System.out.println("for-each: " + str);
    str = "";
    while(iterator.hasNext())
    	str += iterator.next() + " ";
    
    System.out.println("Iterator: " + str);
    str = "";
    while(listiterator.hasNext())
    	str += listiterator.next() + " ";
    
    System.out.println("ListIterator: " + str);
    str = "";
    int counter = 0;
    while(listiterator.hasPrevious()) {
    	if (counter == 0) {
    		str += listiterator.previous();
    	}
    	else {
    		str += " " + listiterator.previous();
    	}
    	counter++;
    }
    	
    
    System.out.println("Inverso: " + str);
  }
}
