package Usuarios.Avatares;

import Excepciones.AI.CambiarModo;
import Tableros.Tablero;

import java.util.ArrayList;

public class Esfinge extends Avatar{
    public Esfinge(Usuario jugador){
        super(jugador, "esfinge");
    }

    @Override
    public boolean isModo() {
        return super.isModo();
    }

    @Override
    public boolean moverEnAvanzado(ArrayList<Integer> valores, Tablero tablero) {
        return false;
    }

    public String toString(){
        String r="";
        r+="\n id: " + super.getSymbol();
        r+="\n tipo: esfinge";
        r+= "\n casilla: "+ super.getPosicion().getNombre();
        r+= "\n jugador: "+ super.getJugador().getNombre();
        r+="\n Edificios: \n";
        r += "Casas:";
        if(!this.getJugador().getCasas().isEmpty()){
            r += "[";
            for (int i = 0; i< this.getJugador().getCasas().size(); i++){
                r +=this.getJugador().getCasas().get(i).getId();
            }
            r += "]\n";
        }else{
            r += "Ninguna\n";
        }
        r += "Hoteles:";
        if(!(this.getJugador().getHoteles().isEmpty())){
            r += "[";
            for (int i = 0; i< this.getJugador().getHoteles().size(); i++){
                r += this.getJugador().getHoteles().get(i).getId();
            }
            r += "]\n";
        }else{
            r += "Ninguna\n";
        }
        r += "Piscinas:";
        if(!(this.getJugador().getPiscinas().isEmpty())){
            r += "[";
            for (int i = 0; i< this.getJugador().getPiscinas().size(); i++){
                r += this.getJugador().getPiscinas().get(i).getId();
            }
            r += "]\n";
        }else{
            r += "Ninguna\n";
        }
        r += "Pistas:";
        if(!(this.getJugador().getPistas().isEmpty())){
            r += "[";
            for (int i = 0; i< this.getJugador().getPistas().size(); i++){
                r += this.getJugador().getPistas().get(i).getId();
            }
            r += "]\n";
        }else{
            r += "Ninguna\n";
        }
        return r;
    }
}
