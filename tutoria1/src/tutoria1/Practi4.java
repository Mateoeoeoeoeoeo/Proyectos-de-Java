package tutoria1;
import java.util.Scanner;
public class Practi4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Calcularemos el IMC");
		System.out.println("Cuantos kilos pesas? En numeros enteros");
		int peso = sc.nextInt();
		System.out.println("Cuantos Mides? En metros");
		double altura = sc.nextDouble();
		double alturaalcua = altura*altura;
		System.out.println("Tu IMC es de "+(peso/alturaalcua)+" kg/m²");
		
	
	}

}
