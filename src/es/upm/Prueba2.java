package es.upm;

import java.util.Scanner;

public class Prueba2 {
	// Reciba un entero y lo transforme en el umbral sumando o restando de 1 en 1
	public static void main(String[] arg) {
		int umbral = 5;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Por favor escriba un entero:");
		
		int x = sc.nextInt(); //lee el siguiente entero que el usuario escribe por pantalla, tengo que poner 'next...? y el tipo de cosa que estoy pidiendo
		
		if(x > umbral) {
			System.out.println("Por encima del umbral");
			System.out.println("Has escrito el número " + x);
			while(x > umbral) {
				System.out.println("Se reduce en 1");
				x--;
			}
			
		}
		else if (x == umbral) {
			System.out.println("Exactamente el umbral");
		}
		else {
			System.out.println("Por debajo del umbral");
			// Sumarle 1 tantas veces como sea necesario para llegar al umbral
			for (int i = x; i < umbral; i++) {
				System.out.println("Se incrementa en 1");
				x++;
			}
		}
		
	}
}
// lo que pasa en las llaves se queda en las llaves
/* si yo pongo 
 * Scanner sc = new Scanner(System.in);
 * System.out.println("Por favor escriba un entero:");
 * 
 * entre llaves luego lo de int x = sc... daria error pq no veria lo de scanner entonces es como si no estuviera definido
 */
