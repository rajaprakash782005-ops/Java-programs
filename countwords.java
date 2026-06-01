import java.util.Scanner;
public class countwords{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.print("Enter the Sentence: ");
String sentence = sc.nextLine();
String[] words = sentence.trim().split("\\s+");
System.out.println("The count of the word : " + words.length);
sc.close();
}
}