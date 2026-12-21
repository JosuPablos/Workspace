package ejerciciosBucles01;

import java.util.Scanner;

public class Ejercicio07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		int opcion=0;
		char operacion=0;
		char operacionC=0;
		int num1=0;
		int num2=0;
		int num3=0;
		int num4=0;
		
		do {
		System.out.println("Buenas, por favor, escoja  una opción:");
		System.out.println("1- Operaciones simples");
		System.out.println("2- Operaciones complejas");
		System.out.println("3- Salir");
		opcion= sc.nextInt();
			if (opcion == 1) {
				System.out.println("Elija una de las siguentes opciones:");
				System.out.println("a- Suma");
				System.out.println("b- Resta");
				System.out.println("c- Multiplicacion");
				System.out.println("d- Division");
				operacion=sc.next().charAt(0);
				if (operacion == 'a') {
					System.out.println("Introduzca el primer numero:");
					num1 = sc.nextInt();
					System.out.println("Introduzca el segundo numero:");
					num2 = sc.nextInt();
					System.out.println("El resultado de tu suma es: "+ (num1 + num2));	
				} else if (operacion == 'b') {
					System.out.println("Introduzca el primer numero:");
					num1 = sc.nextInt();
					System.out.println("Introduzca el segundo numero:");
					num2 = sc.nextInt();
					System.out.println("El resultado de tu resta es: "+ (num1 - num2));
				} else if (operacion == 'c') {
					System.out.println("Introduzca el primer numero:");
					num1 = sc.nextInt();
					System.out.println("Introduzca el segundo numero:");
					num2 = sc.nextInt();
					System.out.println("El resultado de tu multiplicacion es: "+ (num1 * num2));	
				} else if (operacion == 'd') {
					System.out.println("Introduzca el primer numero:");
					num1 = sc.nextInt();
					System.out.println("Introduzca el segundo numero:");
					num2 = sc.nextInt();
					if (num2 == 0) {
						System.out.println("No se puede dividir entre cero.");
					}else {
						System.out.println("El resultado de tu division es: "+ ((double)num1/num2));	
					}
				}else {
					System.out.println("Ha escogido una opcion invalida.");
					}
				} else if (opcion == 2) {
				System.out.println("Elija una de las siguentes opciones:");
				System.out.println("a- Potencia");
				System.out.println("b- Raiz cuadrada");
				operacionC = sc.next().charAt(0);
				if (operacionC == 'a') {
					System.out.println("Introduzca el numero de la base: ");
					num3 = sc.nextInt();
					System.out.println("Introduzca el numero de la potencia: ");
					num4 = sc.nextInt();
					System.out.println("El resultado de su operacion es: "+ Math.pow(num3, num4));
				}else if (operacionC == 'b') {
					System.out.println("Introduzca su numero: ");
					num3=sc.nextInt();
					if (num3 < 0) {
						System.out.println("No se puede calcular la raiz cuadrada de un numero negativo.");
					}
					System.out.println("El resultado de su operacion es: "+Math.sqrt(num3));
				}else {
					System.out.println("Ha escogido una opcion invalida.");
				}
			} else if (opcion != 3) {
				System.out.println("Ha escogido una opcion invalida.");
				}
		} while (opcion != 3);
		System.out.println("Ha salido del programa, vuelva pronto.");
		sc.close();
	}
}
