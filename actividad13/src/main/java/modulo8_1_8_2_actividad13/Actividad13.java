package modulo8_1_8_2_actividad13;

import java.util.Iterator;
import java.util.ListIterator;

public class Actividad13 {
  public static void main(String[] args) {
    java.util.ArrayList<String> names =
        new java.util.ArrayList<>(java.util.List.of("Ana", "Bob", "Carla"));
    // TODO: recorre la lista de tres formas.
   
    System.out.print("for-each: ");
    for (String nombres : names) {
    	System.out.print(nombres + " ");
    }
    System.out.println();
    System.out.print("Iterator: ");
    Iterator<String> iterator = names.iterator();
    while (iterator.hasNext()) {
    	System.out.print(iterator.next() + " ");
    }
    System.out.println();
    System.out.print("ListIterator: ");
    ListIterator<String> listiterator = names.listIterator();
    while (listiterator.hasNext()) {
    	System.out.print(listiterator.next() + " ");
    }
    System.out.println();
    System.out.print("Inverso: ");
    while (listiterator.hasPrevious()) {
    	System.out.print(listiterator.previous() + " ");
    }
  }
}
