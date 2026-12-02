package tutoria1;
import java.util.Scanner;
public class Practi3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Ingresa datos para calcular un Cuadrado");
		System.out.println("Ingresa los cm de primer lado");
		int Lado1 = sc.nextInt();
		System.out.println("Ingresa los cm del segundo lado");
		int Lado2 = sc.nextInt();
		
		System.out.println("El area de tu cuadrado es de "+Lado1*Lado2+"CM");
		

	}

}
