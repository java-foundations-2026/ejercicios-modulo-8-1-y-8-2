package modulo8_1_8_2_actividad13;

import java.util.Iterator;
import java.util.ListIterator;

public class Actividad13 {
  public static void main(String[] args) {
    java.util.ArrayList<String> names =
        new java.util.ArrayList<>(java.util.List.of("Ana", "Bob", "Carla"));
    // TODO: recorre la lista de tres formas.
    
    
    //for each
    System.out.print("for-each:" );
    for(String name:names) {
    	System.out.print( " " + name);
    }
    
    
   //Iterator
    Iterator<String> iterator = names.iterator();
    //System.out.println("\n");
    System.out.print("\nIterator:");
    while(iterator.hasNext()) {
    	System.out.print(" " + iterator.next());    	       	
    }
    
    
    //ListIterator
    ListIterator<String> litr = names.listIterator();
    System.out.print("\nListIterator:");
    while (litr.hasNext()) {
    	System.out.print(" " + litr.next());
    }

    System.out.print("\nInverso: ");
    while (litr.hasPrevious()) {
    	System.out.print(litr.previous() + " ");
    }
    
    
    
    
    
    
    
  }
}
