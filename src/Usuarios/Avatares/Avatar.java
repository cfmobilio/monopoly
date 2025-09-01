package Usuarios.Avatares;

import Excepciones.FR.Dinero;
import Interfaces.ConsolaNormal;
import Tableros.Casilla;
import Tableros.Juego;
import Tableros.Parking;
import Tableros.Tablero;

import java.util.ArrayList;
import java.util.Random;

public abstract class Avatar {
    private char symbol;
    private boolean inCarcel;
    private Casilla posicion;
    private Usuario jugador;
    private int vecesInCarcel;
    private int vueltas;
    private int vueltastotales;
    private int numero;
    private boolean modo;
    private boolean compra;
    private int pararse;
    private String tipo;


    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //GETTERS
    public char getSymbol() {
        return symbol;
    }
    public boolean getInCarcel() {
        return inCarcel;
    }
    public Casilla getPosicion() {
        return posicion;
    }
    public Usuario getJugador() {
        return jugador;
    }
    public int getVecesInCarcel(){return vecesInCarcel;}
    public int getVueltas() {
        return vueltas;
    }
    public int getVueltastotales() {
        return vueltastotales;
    }
    public int getNumero() {
        return numero;
    }
    public boolean isModo() {
        return modo;
    }

    public boolean isCompra() {
        return compra;
    }
    public int getPararse() {
        return pararse;
    }
    public String getTipo() {
        return tipo;
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //SETTERS
    public void setPosicion(Casilla c){
        this.posicion=c;
    }
    public void entrarCarcel() {
        this.inCarcel = true;
        this.vecesInCarcel = 0;
    }
    public void salirCarcel(){
        this.inCarcel=false;
        this.vecesInCarcel=0;
    }
    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }
    public void setVecesInCarcel(int vecesInCarcel) {
        if(vecesInCarcel>0 || vecesInCarcel<3){
            this.vecesInCarcel = vecesInCarcel;
        }else {
            Juego.consolaNormal.imprimir("Error, no puede ser negativo o mayor que 3");
        }
    }
    public void setJugador(Usuario jugador){
        this.jugador = jugador;
    }
    public void setVueltas(int vueltas) {
        if(vueltas>0){
            this.vueltas = vueltas;
        }else{
            Juego.consolaNormal.imprimir("Error, las vueltas no pueden ser menor a 0");
        }
    }
    public void setVueltastotales(int vueltastotales) {
        this.vueltastotales = vueltastotales;
    }
    public boolean equals(Avatar av){
        if(av.symbol==this.symbol){
            return true;
        }else{
            return false;
        }
    }
    public void setModo(boolean modo) {
        this.modo = modo;
    }

    public void setCompra(boolean compra) {
        this.compra = compra;
    }

    public void setPararse(int pararse) {
        this.pararse = pararse;
    }


    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //CONSTRUCTORES
    public Avatar(Usuario jugador, String tipo) {
        this.symbol = generaSimboloAleatorio();
        this.posicion = null; // porque cada avatar empieza desde la casilla salida
        this.inCarcel = false; // porque el juego empieza con el jugador que no está en el cárcel
        this.vecesInCarcel=0;
        this.jugador = jugador;
        this.numero = jugador.getNumero();
        this.vueltas = 0;
        this.vueltastotales = 0;
        this.modo = false;
        this.tipo = tipo;
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //FUNCIONALIDADES ADICIONALES

    public void moverEnBasico(ArrayList<Integer> valores, Tablero tablero){
        ConsolaNormal consolaNormal = new ConsolaNormal();

        if(valores.get(1) == 1){
            if(this.getJugador().getDadosdobles()==3){
                consolaNormal.imprimir("Dados dobles 3 veces, vas a la carcel");
                tablero.mandarcarcel(this.getJugador());
                this.getJugador().setDadosdobles(0);
            }else{
                this.getJugador().setVecesPosibles(this.getJugador().getVecesPosibles() + 1);
                tablero.moverse(this,valores.get(0));
                this.posicion.activarCasilla(this.getJugador(),valores.get(0), (Parking) tablero.getLados().get(2).get(0), tablero);
            }
        }else{
            if (this.getJugador().getAv().getInCarcel()) {
                consolaNormal.imprimir("El usuario está en la carcel. No ha sacado dados dobles, y no puede moverse");
                if(this.getJugador().getAv().getVecesInCarcel() >= 3){
                    salirCarcel(this.getInCarcel(),this.getJugador(),tablero.getBanco());
                }
                vecesInCarcel += 1;
            }else{
                tablero.moverse(this,valores.get(0));
                this.getJugador().setDadosdobles(0);
                this.posicion.activarCasilla(this.getJugador(),valores.get(0), (Parking) tablero.getLados().get(2).get(0), tablero);
                consolaNormal.imprimir("");
            }
        }
        this.getJugador().setnTiradas(this.getJugador().getnTiradas() + 1);
        this.getJugador().setVecesTiradas(this.getJugador().getVecesTiradas() + 1);
    }

    //Este método, lo que hará será moverse y devolver un valor que nos indique si
    //ya está en la posición final. Si este valor es true, entonces perfecto, ya para en la clase Juego
    public abstract boolean moverEnAvanzado(ArrayList<Integer> valores, Tablero tablero);

    public void salirCarcel(boolean inCarcel, Usuario usuario, Usuario banca) {
        ConsolaNormal consolaNormal = new ConsolaNormal();

        float valorSalida;
        valorSalida = (float)(banca.getVuelta()*0.25);
        //Si el usuario lleva menos de tres turnos en la carcel
        if (usuario.getAv().getVecesInCarcel()< 3){
            String opcion = consolaNormal.leer("¿Desea pagar el impuesto de salida o probar suerte con los dados?");

            switch(opcion){
                case "pagar":
                    try{
                        usuario.setFortuna(usuario.getFortuna()-valorSalida);
                        consolaNormal.imprimir(usuario.getNombre() + "ha pagado" + valorSalida + "y sale de la carcel");
                        usuario.getAv().salirCarcel();
                    }catch (Dinero d){
                        consolaNormal.imprimir(d.getMessage());
                        consolaNormal.imprimir("El usuario no puede realizar el pago");
                        usuario.setEsSolvente(false);
                        usuario.getAv().setVecesInCarcel(usuario.getAv().getVecesInCarcel() + 1);
                    }

                    break;
                case "tirar":
                    ArrayList<Integer> valores = usuario.getAv().lanzarDados();
                    if (valores.get(1)==1){
                        usuario.getAv().salirCarcel();
                        consolaNormal.imprimir("Se han sacado doble dados y se sale de la carcel");
                        usuario.getAv().salirCarcel();
                    }else{
                        consolaNormal.imprimir("El usuario no ha podido sacar dobles dados");
                    }
            }
            usuario.getAv().setVecesInCarcel(usuario.getAv().getVecesInCarcel() + 1);
        }
        else{
            try {
                usuario.setFortuna(usuario.getFortuna()-valorSalida);
                consolaNormal.imprimir(usuario.getNombre()+ " ha pagado "+ valorSalida + " y sale de la carcel. \n");
                usuario.getAv().salirCarcel();
            }catch (Dinero d){
                consolaNormal.imprimir(d.getMessage());
                consolaNormal.imprimir("El usuario no puede realizar el pago");
                usuario.setEsSolvente(false);
            }
        }
    }
    private char generaSimboloAleatorio() {
        Random random = new Random();
        int randomAscii = random.nextInt(26) + 65; // determina valor aleatorio entre 65 y 90;
        return (char) randomAscii;
    }
    public ArrayList<Integer> lanzarDados() {
        Random random = new Random();
        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;

        int dd = 0;
        if(dado1 == dado2){
            dd = 1;
        }

        ArrayList<Integer> valores = new ArrayList<>();
        valores.add(suma);
        valores.add(dd);

        return valores;
    }
    public ArrayList<Integer> lanzarDados(int valor1, int valor2){
        int suma = valor1 + valor2;

        int dd = 0;
        if(valor1 == valor2){
            dd = 1;
        }

        ArrayList<Integer> valores = new ArrayList<Integer>();
        valores.add(suma);
        valores.add(dd);

        return valores;
    }
}
