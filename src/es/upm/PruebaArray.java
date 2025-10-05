package es.upm;

public class PruebaArray {

	public static void main(String[] args) {
		int [] a1 = {1,2,3,4}; // mochila león
		int a2[] = {1,2,3,4}; // mochile elefante
		int a3[] = new int[4];
		
		int x = 3;
		int y = 3;
		
		System.out.println("x == y: " +(x == y)); //true
		System.out.println("a1 == a2: " +(a1 == a2));//false
		
		System.out.println("Longitud a1: " + a1.length);
		
		System.out.println("a1[1] == a2[1]: " + (a1[1] == a2[1]));
		
		a2[1] = 5;
		
		System.out.println("a2[1]: " + a2[1]);
		
	}

}
