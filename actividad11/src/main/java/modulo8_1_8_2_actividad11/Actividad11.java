package modulo8_1_8_2_actividad11;

public class Actividad11 {
  public static void main(String[] args) {
    String[] students = {"Amy", "Bob", "Cindy", "David"};
    String str = "";
    int counter = 0;
    for (String str2 : students) {
    	if (counter == 0) {
        	str += str2;
    	}else {
    		str += ", " + str2 ;
    	}
    	counter++;
    	
    }
    System.out.println("[" + str + "]");
    		System.out.println("Tamaño: " + students.length);
  }
}
