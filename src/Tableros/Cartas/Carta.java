package Tableros.Cartas;
import java.util.ArrayList;
import Tableros.Casilla;
import Tableros.*;
import Usuarios.Avatares.Avatar;
import Usuarios.Avatares.Usuario;


public abstract class Carta {
    private ArrayList<Carta> cartas;
    int indice;
    private String tipo;

    ////////////////////////////////////////////////////////////////////////////////////////
    //GETTERS
    public int getIndice() {
        return indice;
    }

    public String getTipo() {
        return tipo;
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//CONSTRUCTORES

    public Carta(int indice, String tipo) {
        this.tipo = tipo;
        this.indice = indice;

    }

    public abstract void accion(Usuario usuario, Usuario banco, ArrayList<Avatar> avatares,Parking parking, Tablero tablero);



}
