package modulo8_1_8_2_actividad15;

import java.util.ArrayList;
import java.util.Scanner;
public class Actividad15 {
  public static void main(String[] args) {
    // TODO: implementa el sistema de calificaciones.
	  Scanner sc = new Scanner(System.in);
	  System.out.println("De cuantos alumnos se va a hacer media de las notas");
	  
	  //Aqui pondremos cuantos alumnos hay en el array
	  int totalAlumnos = sc.nextInt();
	  
	  //Esto guardara los nombres de los alumnos.
	  ArrayList<String> nombres = new ArrayList<String>();
	  double[] notas = new double[totalAlumnos];
	  
	  //Ahora crearemos el bucle que leera los nombres y las notas de los alumnos.
	  System.out.println("Escriba el nombre del alumno y la nota");
	  for(int i = 0; i < totalAlumnos;i++) {
		  System.out.print("Nombre: ");
		  nombres.add(sc.next());
		  System.out.print("Nota: ");
		  notas[i] = sc.nextDouble();
		  System.out.println("\n");
	  }
	  //Esto hace que se recorra la lista de nombre y notas que acabamos de crear
	  //para que se imprima en un formato mas legible
	  for(int i = 0; i < nombres.size(); i++) {
		  System.out.println(nombres.get(i)+ ": " + notas[i]);
	  }
	  //Esto es para calcular la nota media
	  double suma = 0;
	  for(int i = 0; i < notas.length; i++) {
		  suma += notas[i];
	  }
	  double media = suma / notas.length;
	  System.out.println("Media: " + media);
	  //Esto escribe quien esta por encima de la media
	  for(int i = 0; i <notas.length;i++) {
		  if (notas[i] > media){
			  System.out.println("Sobre la media: " + nombres.get(i));
		  }
	  }
	  //y esto elimina a los alumnos que no han llegado a la media
	  for(int i = notas.length - 1; i >= 0; i--) {
	  if(notas[i] < media) {
		  System.out.println("Alumno eliminado: " + nombres.get(i));
		  nombres.remove(i);
	  }
	}
	  System.out.println("Estudiantes: "+nombres);
	  
  }
}
