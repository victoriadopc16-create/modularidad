/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.util.Scanner;

/**
 *
 * @author Alumno Cisco C7
 */
public class Lectura {

    private Scanner leer = new Scanner(System.in);

    public String cadena() {
        return leer.nextLine();
    }

    public String cadenaMayuscula() {
        return cadena().toUpperCase();
    }

    public String cadenaMinuscula() {
        return cadena().toLowerCase();
    }

    public int intero() {
        return Integer.parseInt(leer.nextLine());
    }

    public double decimal() {
        return Double.parseDouble(leer.nextLine());
    }

    public char letra() {
        return cadena().charAt(0);
    }

    public void cerrar() {
        leer.close();
    }
}
