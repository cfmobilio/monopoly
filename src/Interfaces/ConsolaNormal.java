package Interfaces;

import java.util.Scanner;

public class ConsolaNormal implements Consola{
    public void imprimir(String mensaje){
        System.out.println(mensaje);
    }
    public String leer(String descripcion){
        System.out.println(descripcion);
        Scanner scan = new Scanner(System.in);
        String mensaje = scan.nextLine();
        return mensaje;
    }
    public int leer_e(String descripcion){
        System.out.println(descripcion);
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        return n;
    }
}
