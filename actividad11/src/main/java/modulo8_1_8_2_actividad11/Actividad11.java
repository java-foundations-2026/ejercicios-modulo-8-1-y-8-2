package modulo8_1_8_2_actividad11;
import java.util.ArrayList;
public class Actividad11 {
  public static void main(String[] args) {
    // TODO: crea la lista de estudiantes.
	  ArrayList<String> nombres = new ArrayList<String>();
	  nombres.add("Amy");
	  nombres.add("Bob");
	  nombres.add("Cindy");
	  nombres.add("David");
	  System.out.println(nombres);
	  System.out.println("Son "+nombres.size()+" alumnos.");
  }
}
