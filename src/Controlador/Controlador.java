/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author samue
 */
import Modelo.NumeroModelo;
import Vista.Vista;
import Modelo.IgualNumeroModelo;

public class Controlador {

    public static void main(String[] args) {
        //instanciar
        NumeroModelo modelo = new NumeroModelo();
        Vista vista = new Vista();
        IgualNumeroModelo igual = new IgualNumeroModelo();
        int n1 = vista.pedirNumero("primer");
        int n2 = vista.pedirNumero("segundo");
        int n3 = vista.pedirNumero("tercero");
        
        //ejecutamos la lógica del programa.
        
       modelo.setNumero1(n1);
       modelo.setNumero2(n2);
       modelo.setNumero3(n3);
       
       igual.setNumero1(n1);
       igual.setNumero2(n2);
       igual.setNumero3(n3);
       
       String resultadoIgual = igual.indicarIgual();
       int resultado = modelo.calcularMayor();
       vista.mostrarResultado(resultado, resultadoIgual );
        
    }

}
