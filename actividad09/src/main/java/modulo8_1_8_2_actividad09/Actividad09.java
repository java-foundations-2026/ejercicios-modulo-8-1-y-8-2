package modulo8_1_8_2_actividad09;

public class Actividad09 {
  public static void main(String[] args) {
    java.util.Scanner scanner = new java.util.Scanner(System.in);
    double[] scores = {70, 80, 90, 60, 100};
    double total = 0;
    double media = 0;
    for (double num : scores) {
    	total+=num;
    }
    media = total / scores.length;
    System.out.println("Media: " + media);
    // TODO: lee las notas y calcula la media.
  }
}
