package tutoria1;
import java.util.Scanner;

public class Pacti2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Escribe los nombres de la familia");
		
				System.out.println("Ingresa el primer nombre del Padre");
				String PrimNombrePa = sc.next();
				System.out.println("Ingresa el segundo nombre del Padre");
				String SeguNombrePa = sc.next();
				System.out.println("Ingresa el primer apellido del Padre");
				String PrimApellidoPa = sc.next();
				System.out.println("Año de nacimiento del Padre");
				int AnioPa = sc.nextInt();

			
			 
				System.out.println("Ingresa el primer nombre de la Madre");
				String PrimNombreMa = sc.next();
				System.out.println("Ingresa el segundo nombre de la Madre");
				String SeguNombreMa = sc.next();
				System.out.println("Ingresa el primer apellido de la Madre");
				String PrimApellidoMa = sc.next();
				System.out.println("Año de nacimiento de la Madre");
				int AnioMa = sc.nextInt();
				
		
			
			
				System.out.println("Ingresa el primer nombre del hijo");
				String PrimNombreHio = sc.next();
				System.out.println("Ingresa el segundo nombre del hijo");
				String SeguNombreHio = sc.next();
				System.out.println("Ingresa el primer apellido del hijo");
				String PrimApellidoHio = sc.next();
				System.out.println("Año de nacimiento del hijo");
				int AnioHio = sc.nextInt();
			
						
			 
				System.out.println("Ingresa el primer nombre de la hija");
				String PrimNombreHia = sc.next();
				System.out.println("Ingresa el segundo nombre de la hija");
				String SeguNombreHia = sc.next();
				System.out.println("Ingresa el primer apellido de la hija");
				String PrimApellidoHia = sc.next();
				System.out.println("Año de nacimiento de la hija");
				int AnioHia = sc.nextInt();
			
				System.out.println("El nombre completo del Padre es "+PrimNombrePa + SeguNombrePa+ PrimApellidoPa+ " y tiene "+ (2026-AnioPa)+ " años");
				System.out.println("El nombre completo de la Madre es "+PrimNombreMa + SeguNombreMa+ PrimApellidoMa+ " y tiene "+ (2026-AnioMa)+ " años");
				System.out.println("El nombre completo del Hijo es "+PrimNombreHio + SeguNombreHio+ PrimApellidoHio+ " y tiene "+ (2026-AnioHio)+ " años");
				System.out.println("El nombre completo de la Hija es "+PrimNombreHia + SeguNombreHia+ PrimApellidoHia+ " y tiene "+ (2026-AnioHia)+ " años");
				
		}	

			
		
	}


