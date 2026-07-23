package modulo8_1_8_2_actividad05;

public class Actividad05 {
  public static void main(String[] args) {
    java.util.ArrayList<String> students = new java.util.ArrayList<>();
    students.add("Ana");
    students.add("Bob");
    System.out.println("Primero: " + students.get(0));
    
    
    students.set(1,"Robert");
    System.out.println("Lista: " + students);
  }
}
