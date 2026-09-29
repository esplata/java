/*
 * PerimetroQuadrato.java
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


public class PerimetroQuadrato {
	
	public static void main (String[] args) {
		int lato;
		System.out.println("Tra le altre, so anche calcolare il perimero di un quadrato...");
		System.out.print("inserisci il lato del quadrato: ");
		Scanner keyboardScanner = new Scanner(System.in);
		lato = keyboardScanner.nextInt();
		System.out.println("il Perimetro di un quadrato con lato " + lato);
		System.out.println("è: " + (lato * 4));
		
	}
}

