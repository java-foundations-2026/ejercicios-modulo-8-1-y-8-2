package modulo8_1_8_2_actividad06;

import java.util.ArrayList;

public class Actividad06 {
  public static void main(String[] args) {
    // TODO: crea y recorre el array de nombres.
	  
	  ArrayList<String> name = new ArrayList<String>();
	  
	  name.add("Ana");
	  name.add("Bruno");
	  name.add("Carla");
	  name.add("Diego");
	  
	  
	  for(int i = 0; i < name.size(); i++) {
		  
		  System.out.println(name.get(i));
		  
	  }
	  
  }
}
