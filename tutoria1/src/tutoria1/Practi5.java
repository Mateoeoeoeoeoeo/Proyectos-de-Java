package tutoria1;
import java.util.Scanner;
public class Practi5 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Ingresa el presio de siete productos");
	int pro1 = sc.nextInt();
	int pro2 = sc.nextInt();
	int pro3 = sc.nextInt();
	int pro4 = sc.nextInt();
	int pro5 = sc.nextInt();
	int pro6 = sc.nextInt();
	int pro7 = sc.nextInt();
	int compraFinal = pro1+pro2+pro3+pro4+pro5+pro6+pro7;
	double IVA = 0.22*compraFinal;
	double compraFinalIVA = compraFinal+IVA;
	System.out.println("El presio total con IVA es de "+compraFinalIVA);

	}

}
