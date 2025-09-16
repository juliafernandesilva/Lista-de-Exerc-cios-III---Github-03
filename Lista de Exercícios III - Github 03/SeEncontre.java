import java.util.Scanner;
public class SeEncontre {
public static void main(String[] args) {

String salaDesejada = "A219";
String salaInformada = " ";
Scanner scanner = new Scanner(System.in);
System.out.print("digite o numero da sala: ");
salaInformada = scanner.next();

if (salaDesejada.equals(salaInformada)) {
    System.out.println("voce se encontrou");
} else {
    System.out.println("voce nao se encontrou");
scanner.close();
}
}
}