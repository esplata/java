/*
 * PerimetroRettangolo.java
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


public class PerimetroRettangolo {
	
	public static void main (String[] args) {
		int intBase, intAltezza;

        Scanner keyboardScanner = new Scanner(System.in);

        System.out.println("Tra le altre, so anche calcolare il perimero di un rettangolo...");
		System.out.print("inserisci la base del rettangolo: ");
		intBase = keyboardScanner.nextInt();
		System.out.print("inserisci l'altezza del rettangolo: ");
		intAltezza = keyboardScanner.nextInt();
		System.out.print("il Perimetro del rettangolo ");
		System.out.println("è: " + ((intBase * 2) + (intAltezza*2)));
	}
}

