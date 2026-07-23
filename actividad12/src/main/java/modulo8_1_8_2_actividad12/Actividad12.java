package modulo8_1_8_2_actividad12;

public class Actividad12 {
  public static void main(String[] args) {
    java.util.ArrayList<String> students =
        new java.util.ArrayList<>(java.util.List.of("Amy", "Bob", "Cindy", "David"));
    // TODO: inserta y elimina estudiantes.
    
    students.add(0,"Nick");
    students.add(1,"Mike");
    
    students.remove(3);
    
    
    System.out.println(students);
    System.out.println("Tamaño: " + students.size());
    
  }
}
