package modulo8_1_8_2_actividad15;

import java.util.ArrayList;

public class Actividad15 {
    public static void main(String[] args) {

        ArrayList<String> estudiantes = new ArrayList<>();
        ArrayList<Double> calificacion = new ArrayList<>();

        estudiantes.add("Ana");
        calificacion.add(8.0);
        estudiantes.add("Luis");
        calificacion.add(6.0);
        estudiantes.add("Martha");
        calificacion.add(9.0);
        
        double suma = 0;
      
        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println(estudiantes.get(i) + ": " + calificacion.get(i));
            suma += calificacion.get(i);
          
           
        } System.out.println("Media: " + suma/calificacion.size());
          
        for (int i = 0; i < estudiantes.size(); i++) {
            if (calificacion.get(i) > suma/calificacion.size()) {
                System.out.println("Sobre la media: " + estudiantes.get(i));
                
            }
           
        } for (int i = 0; i < estudiantes.size(); i++) {
        	 if (calificacion.get(i) < suma/calificacion.size()) {
                System.out.println("Eliminado: " + estudiantes.get(i));
            	estudiantes.remove(i);
            } 
        }
        
        
        System.out.println("Estudiantes: " + estudiantes);
        
        
      
    }
}