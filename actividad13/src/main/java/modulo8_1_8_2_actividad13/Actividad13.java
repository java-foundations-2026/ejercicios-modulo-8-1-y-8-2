package modulo8_1_8_2_actividad13;

import java.util.Iterator;
import java.util.ListIterator;

public class Actividad13 {
  public static void main(String[] args) {
	  System.out.print("Con for-each: ");
    java.util.ArrayList<String> names =
        new java.util.ArrayList<>(java.util.List.of("Ana", "Bob", "Carla"));
    // TODO: recorre la lista de tres formas.
    for(String name : names) {
    	System.out.print(name+", ");
    }
    System.out.println("\n");
    //////////////////////////////////
    System.out.print("Con iterator: ");
    Iterator<String>name = names.iterator();
    while(name.hasNext()) {
    	String n = name.next();
    	System.out.print(n+", ");
    }
    System.out.println("\n");
    System.out.println("Con ListIterator");
    System.out.print("Sentido hacia delante: ");
    ListIterator<String> listName = names.listIterator();
    while(listName.hasNext()) {
    	System.out.print(listName.next()+", ");
    }
    System.out.println("\n");
    System.out.print("Sentido contrario: ");
    while(listName.hasPrevious()) {
    	System.out.print(listName.previous()+", ");
    }
    
  }
}
