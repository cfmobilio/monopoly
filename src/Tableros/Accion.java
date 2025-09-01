package Tableros;

import Usuarios.Avatares.Usuario;

public abstract class Accion extends Casilla{

    public Accion(String nombre, int posicion){
        super(nombre, posicion);
    }
    
    public abstract void activarCasilla(Usuario user, int nDados, Parking p, Tablero t);

    public String toString(){
        String s=super.toString();
        return s;
    }
}

