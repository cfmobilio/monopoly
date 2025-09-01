package Tableros;

import Usuarios.Avatares.Usuario;

public class Especial extends Casilla{
    String tipo;

    public Especial (String nombre, int posicion, String tipo){
        super(nombre, posicion);
        this.tipo=tipo;
    }

    public void activarCasilla(Usuario user, int nDados, Parking p, Tablero t){
        switch (tipo) {
            case "IrCarcel":
                t.mandarcarcel(user);
                break;
            case "Inicial":
                t.pasarinicio(user.getAv());
                break;
        }
    }

    @Override
    public String toString() {
        String toString = "";
        toString+= "\n Tipo: " + this.tipo;
        toString+= super.toString();
        return toString;
    }
}
