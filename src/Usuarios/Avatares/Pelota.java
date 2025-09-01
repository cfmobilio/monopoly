package Usuarios.Avatares;

import Interfaces.ConsolaNormal;
import Tableros.Juego;
import Tableros.Parking;
import Tableros.Tablero;

import java.util.ArrayList;

public class Pelota extends Avatar{
    public boolean isModo() {
        return super.isModo();
    }
    public void setModo(boolean modo) {
        super.setModo(modo);
    }
    public Pelota(Usuario jugador){
        super(jugador,"pelota");
    }

    @Override
    public boolean moverEnAvanzado(ArrayList<Integer> valores, Tablero tablero){
        if (valores.get(1) == 1){
            this.getJugador().setDadosdobles(this.getJugador().getDadosdobles() + 1);
            if(this.getJugador().getDadosdobles()==3){
                Juego.consolaNormal.imprimir("Dados dobles 3 veces, vas a la carcel");
                tablero.mandarcarcel(this.getJugador());
                this.getJugador().setDadosdobles(0);
                return true;
            }else{
                this.getJugador().setVecesPosibles(this.getJugador().getVecesPosibles() + 1);

                if(valores.get(0) > 4){
                    tablero.moverse(this.getJugador().getAv(),1);
                    if(this.getJugador().getAv().getPosicion().getPosicion() % 2 != 0 && this.getPosicion().getPosicion() > 4){
                        this.getPosicion().activarCasilla(this.getJugador(),valores.get(0), (Parking) tablero.getLados().get(2).get(0), tablero);
                        //menu_avanzado(usuario,this.tablero.getBanco());
                        return false;
                    }else{
                        if(valores.get(1) != valores.get(2)){
                            return true;
                        }else{
                            if(this.getPosicion().getPosicion() %2 == 0){
                                this.getPosicion().activarCasilla(this.getJugador(),valores.get(0), (Parking) tablero.getLados().get(2).get(0), tablero);
                            }
                            return true;
                        }
                    }

                }else{
                    int c = 0;
                    while(c != valores.get(0)){
                        tablero.moverse(this.getJugador().getAv(),1);
                        c += 1;
                    }
                    this.getPosicion().activarCasilla(this.getJugador(),valores.get(0), (Parking) tablero.getLados().get(2).get(0), tablero);
                    return true;
                }
            }
        }else {
            if (this.getJugador().getAv().getInCarcel()) {
                Juego.consolaNormal.imprimir("El usuario está en la carcel. No ha sacado dados dobles, y no puede moverse");
                if(this.getJugador().getAv().getVecesInCarcel() >= 3){
                    salirCarcel(this.getInCarcel(),this.getJugador(),tablero.getBanco());
                }
                this.setVecesInCarcel(this.getVecesInCarcel()+1);
                return true;
            }else{
                if(valores.get(0) > 4){
                    tablero.moverse(this.getJugador().getAv(),1);
                    if(this.getJugador().getAv().getPosicion().getPosicion() % 2 != 0 && this.getPosicion().getPosicion() > 4){
                        this.getPosicion().activarCasilla(this.getJugador(),valores.get(0), (Parking) tablero.getLados().get(2).get(0), tablero);
                        //menu_avanzado(usuario,this.tablero.getBanco());
                        return false;
                    }else{
                        if(!valores.get(1).equals(valores.get(2))){
                            return true;
                        }else{
                            if(this.getPosicion().getPosicion() %2 == 0){
                                this.getPosicion().activarCasilla(this.getJugador(),valores.get(0), (Parking) tablero.getLados().get(2).get(0), tablero);
                            }
                            return true;
                        }
                    }

                }else{
                    int c = 0;
                    while(c != valores.get(0)){
                        tablero.moverse(this.getJugador().getAv(),1);
                        c += 1;
                    }
                    this.getPosicion().activarCasilla(this.getJugador(),valores.get(0), (Parking) tablero.getLados().get(2).get(0), tablero);
                    return true;
                }
            }
        }
    }

    @Override
    public String toString(){
        String r="";
        r+="\n id: " + super.getSymbol();
        r+="\n tipo: pelota";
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
