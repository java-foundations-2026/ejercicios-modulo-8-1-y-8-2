package modulo8_1_8_2_actividad09;

public class Actividad09 {
  public static void main(String[] args) {
    java.util.Scanner scanner = new java.util.Scanner(System.in);
    System.out.println("Teclea las 5 puntuaciones");
    double[] scores = new double[5];
    double suma = 0;

    for (int i = 0; i < scores.length; i++) {
    	scores[i] = scanner.nextDouble();
    	 suma += scores[i];
    }
    // TODO: lee las notas y calcula la media.
    double media = suma / scores.length;

    System.out.println("Media: " + media);
  }
}
