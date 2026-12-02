package tutoria1;
import java.util.Scanner;
public class Pacti1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Escribe un nombre de seis letras, una por una");
		char l1 = 0, l2 = 0, l3 = 0, l4 = 0, l5 = 0, l6 = 0;
		l1 = sc.next().charAt(l1);
		l2 = sc.next().charAt(l2);
		l3 = sc.next().charAt(l3);
		l4 = sc.next().charAt(l4);
		l5 = sc.next().charAt(l5);
		l6 = sc.next().charAt(l6);
		
		System.out.println("Ingresa tu edad");
		int edad = sc.nextInt();
		
		
		System.out.println("Hola "+l1+l2+l3+l4+l5+l6+", tienes "+edad+ " y te faltan "+(65-edad)+" Para Jubilarte");
		}

}


