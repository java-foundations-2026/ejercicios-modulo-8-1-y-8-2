package modulo8_1_8_2_actividad09;

public class Actividad09 {
  public static void main(String[] args) {
    java.util.Scanner scanner = new java.util.Scanner(System.in);
    double[] scores = new double[5];
    // TODO: lee las notas y calcula la media.
    double total = 0;
    double media = 0;
    System.out.println("Escriba 5 notas para poder calcular la media.");
    for(int i = 0; i < scores.length;i++) {
    	scores[i] = scanner.nextDouble();
    }

    for(int i = 0; i < scores.length; i++) {
    	total += scores[i];
    }
    media = total / scores.length;
	System.out.println("Nota media ya calculada: "+media);


  }
}
