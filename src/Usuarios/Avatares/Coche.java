package Usuarios.Avatares;

import Interfaces.ConsolaNormal;
import Tableros.Juego;
import Tableros.Parking;
import Tableros.Tablero;

import java.util.ArrayList;

public class Coche extends Avatar{
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //GETTERS
    public int getPararse() {
        return super.getPararse();
    }
    public boolean isCompra() {
        return super.isCompra();
    }
    public boolean isModo() {
        return super.isModo();
    }
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //SETTERS
    public void setModo(boolean modo) {
        super.setModo(modo);
    }
    public void setPararse(int pararse) {
        super.setPararse(pararse);
    }
    public void setCompra(boolean compra) {
        super.setCompra(compra);
    }
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //CONSTRUCTOR
    public Coche(Usuario jugador){
        super(jugador, "coche");
    }
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //MÉTODOS FUNCIONALES
    @Override
    public boolean moverEnAvanzado(ArrayList<Integer> valores, Tablero tablero){
        if (valores.get(1) == 1){
            if(this.getJugador().getVecesPosibles()==4){
                this.getJugador().setDadosdobles(this.getJugador().getDadosdobles() + 1);
            }
            if(this.getJugador().getDadosdobles()==3){
                Juego.consolaNormal.imprimir("Dados dobles 3 veces, vas a la carcel");
                tablero.mandarcarcel(this.getJugador());
                this.getJugador().setDadosdobles(0);
            }else{
                this.getJugador().setVecesPosibles(this.getJugador().getVecesPosibles() + 1);

                if(valores.get(0) > 4){
                    int c = 0;
                    tablero.moverse(this,valores.get(0));
                    System.out.println("El usuario se mueve "+valores.get(0));
                    this.getPosicion().activarCasilla(this.getJugador(),valores.get(0), (Parking) tablero.getLados().get(2).get(0), tablero);

                }else{
                    tablero.moverse(this,-valores.get(0));
                    this.setPararse(2);
                    this.getPosicion().activarCasilla(this.getJugador(),valores.get(0), (Parking) tablero.getLados().get(2).get(0), tablero);
                    //Incorporar atributo pararse
                    //Aquí tenemos que hacer que se le impida moverse durante los siguientes dos turnos
                    //MIRAR FUNCIÓN CARCEL
                }
            }
        }
        else if(this.getJugador().getVecesPosibles() > this.getJugador().getVecesTiradas()) {
            if (this.getJugador().getAv().getInCarcel()) {
                Juego.consolaNormal.imprimir("El usuario está en la carcel. No ha sacado dados dobles, y no puede moverse");
                if(this.getJugador().getAv().getVecesInCarcel() >= 3){
                    salirCarcel(this.getInCarcel(),this.getJugador(),tablero.getBanco());
                }
                this.setVecesInCarcel(this.getVecesInCarcel()+1);
            }else{
                if(valores.get(0) > 4){
                    int c = 0;
                    tablero.moverse(this,valores.get(0));
                    System.out.println("El jugador se ha movido "+valores.get(0)+" casillas\n");
                    this.getPosicion().activarCasilla(this.getJugador(),valores.get(0), (Parking) tablero.getLados().get(2).get(0), tablero);
                    //tablero.activarCasilla(this.getJugador(),this.getPosicion().getPosicion() + 1);
                    if(this.getJugador().getVecesPosibles() < 4){
                        this.getJugador().setVecesPosibles(this.getJugador().getVecesPosibles()+1);
                    }
                }else{
                    tablero.moverse(this,-valores.get(0));
                    this.setPararse(2);
                    this.getPosicion().activarCasilla(this.getJugador(),valores.get(0), (Parking) tablero.getLados().get(2).get(0), tablero);
                    //tablero.activarCasilla(this.getJugador(),this.getPosicion().getPosicion());
                }
            }
        }

        this.getJugador().setnTiradas(this.getJugador().getnTiradas() + 1);
        this.getJugador().setVecesTiradas(this.getJugador().getVecesTiradas() + 1);

        return true;
    }

    @Override
    public String toString(){
        String r="";
        r+="\n id: " + super.getSymbol();
        r+="\n tipo: coche";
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
