/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author samue
 */
public class IgualNumeroModelo {
private int numero1;
private int numero2;
private int numero3;

public IgualNumeroModelo(){}
public IgualNumeroModelo(int numero1, int numero2,int numero3){
    this.numero1 = numero1;
    this.numero2 = numero2;
    this.numero3 = numero3;
}

    public int getNumero1() {
        return numero1;
    }

    public void setNumero1(int numero1) {
        this.numero1 = numero1;
    }

    public int getNumero2() {
        return numero2;
    }

    public void setNumero2(int numero2) {
        this.numero2 = numero2;
    }

    public int getNumero3() {
        return numero3;
    }

    public void setNumero3(int numero3) {
        this.numero3 = numero3;
    }

    public String indicarIgual(){
    

        if (this.numero1 == this.numero2){
            return "El numero repetido es: "+numero1;
        }
            else if (this.numero1 == this.numero3){
            return "El numero repetido es: "+numero3;}
        
            else if (this.numero2 == this.numero3){
             return "El numero repetido es: "+numero2;
        
    }
          return "No hay numeros repetidos";
        
    }
}
