package Tableros;

import Excepciones.FR.Dinero;
import Interfaces.ConsolaNormal;
import Usuarios.Avatares.Usuario;

public class Parking extends Accion{
    private float bote;

    public float getBote() {
        return bote;
    }
    public void setBote(float bote) {
        this.bote = bote;
    }

    public Parking (String nombre, int posicion){
        super(nombre, posicion);
        this.bote=0;
    }

    @Override
    public void activarCasilla(Usuario user, int nDados, Parking p, Tablero t){
        try{
            user.setFortuna(user.getFortuna()+bote);
        }catch (Dinero d){
            Juego.consolaNormal.imprimir(d.getMessage());
        }
        Juego.consolaNormal.imprimir("El usuario "+ user.getNombre() + " ha caído en la casilla Parking y ha ganado el bote de "+ this.bote + "\n");
        bote=0;
    }

    @Override
    public String toString(){
        String s= "Tipo: Parking\n";
        s+=super.toString();
        s+= "Bote: "+ this.bote + "\n";
        return s;
    }
}
