package excepciones01;

import java.util.Scanner;

public class ExcepcionesEjemplo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner (System.in); 
		int num=0;
		String cadena;
		boolean error;
		do {
			error=false;
			System.out.println("Introduce un numero");
			cadena=sc.next();
			try {
				num = Integer.parseInt(cadena);
			} catch (NumberFormatException er) {
			System.err.println("Error, no has introducido un numero");
			error=true;
			}
		} while (error);
		System.out.println("El numero introducido es: " + num);
		sc.close();
	}
}
