package modulo8_1_8_2_actividad15;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Scanner;

public class Actividad15 {
  public static void main(String[] args) {
	  // Ejemplo de herramienta para introducir datos
	  Scanner sc = new Scanner(System.in);
	  
	  // Construir datos sobre los estudiantes (nombre y nota)
	  ArrayList<String> students = new ArrayList<>();
	  ArrayList<Double> notas = new ArrayList<>();

      students.add("Ana");
      students.add("Luis");
      students.add("Marta");

      notas.add(8.0);
      notas.add(6.0);
      notas.add(9.0);

      // Calcolar media de todas las notas
      double total = 0;
      double media = 0;
      Iterator<String> iterator = students.iterator();
      Iterator<Double> iter2 = notas.iterator();
      while(iterator.hasNext() && iter2.hasNext()) {
      	System.out.println(iterator.next() + ": " + iter2.next());
      } 
      for (double num : notas) {
        total += num;
      }
      media = total / notas.size();
      
      System.out.println("Media: " + media);

      // No requirido - Maximas y minimas notas y a quien pertenecen
      /*
      int maximumindex = 0;
      int minimumindex = 0;
      double maxim = 0;
      double minim = notas.get(0);
      for (int i = 0; i < students.size(); i++) {
    	  if (maxim < notas.get(i)) {
    		  maxim = notas.get(i);
    		  maximumindex = i;
    	  }
    	  if (minim > notas.get(i)) {
    		  minim = notas.get(i);
    		  minimumindex = i;
    	  }
    	  
      }
      */
      
      // Calcular estudiantes con notas sobre la media
      ArrayList<Integer> sobrelamedia = new ArrayList<>();
      for (int i = 0; i < students.size(); i++) {
    	  if (media < notas.get(i)) {
    		  sobrelamedia.add(i);
    	  }
      }
      
      ListIterator<Integer> iterator2 = sobrelamedia.listIterator();
      while(iterator2.hasNext()) {
    	  System.out.println("Sobre la media: " + students.get(iterator2.next()));
      }
      
      // Eliminar un estudiante especificando el nombre
      Iterator<String> iter3 = students.iterator();
	  String student = "Luis";
      while(iter3.hasNext()) {
    	  if (iter3.next().equals(student))
    	  {
    		  iter3.remove();
    		  System.out.println("Eliminado: " + student);
    	  }
      }
      
      // Mostrar los estudiantes que no son eliminados
      System.out.println("Estudiantes: " + students);

     
  }
}
