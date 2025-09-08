package ar.com.codigomariano.primerproyecto;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
	
		Scanner consola =new Scanner(System.in);
		System.out.print("Escriba su nombre:");
		String nombre = consola.nextLine();
		System.out.println("Hola "+nombre+" ,bienvenido al mundo de Java");	
		consola.close();
	}

}
