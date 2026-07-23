package modulo8_1_8_2_actividad09;

public class Actividad09 {
  public static void main(String[] args) {
    java.util.Scanner scanner = new java.util.Scanner(System.in);
    int[] scores = new int[5];
    // TODO: lee las notas y calcula la media.
    
    int counter = 1;
    int sum = 0;
    
    
    
    for(int i : scores) {
    	//System.out.println("Ingresa la nota " + (counter++));
    	int score = scanner.nextInt();
    	scores[i] = score;
    	sum += scores[i];
    }
    
    double average = (double)sum / scores.length;
    
    System.out.println("Media: " + average);
    
  }
  
  
}
