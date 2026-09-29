/*
 * SommaTreInteri.java
 * 
 * Copyright 2026 Cesare Frediani <cesare@debianDesktop-NTBN78G>
 * 
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston,
 * MA 02110-1301, USA.
 * 
 * 
 */
 
 import java.util.Scanner;


public class SommaTreInteri {
	
	public static void main (String[] args) {
		System.out.println("Ciao, so sommare tre numeri interi.");
		System.out.println("Scrivi il primo valore e premi invio.");
		Scanner keyboardScanner = new Scanner(System.in);
		int intInput1 = keyboardScanner.nextInt();
		System.out.println("Scrivi il secondo valore e premi invio.");
		int intInput2 = keyboardScanner.nextInt();
		System.out.println("Scrivi il terzo valore e premi invio.");
		int intInput3 = keyboardScanner.nextInt();
		int risultato = intInput1 + intInput2 + intInput3;
		System.out.println("Il risultato è: ");
		System.out.println(risultato);
	}
}

