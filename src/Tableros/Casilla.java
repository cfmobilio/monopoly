package Tableros;
import Usuarios.Avatares.Avatar;
import Usuarios.Avatares.Usuario;

import java.util.ArrayList;


public abstract class Casilla {
    private String nombre;

    private int posicion;

    private ArrayList<Avatar> avatares;

    private ArrayList<Integer> veces; //Array que nos indica cuantas veces ha estado un avatar en una casilla



    public String getNombre(){return nombre;}

    public int getPosicion(){return posicion;}

    public ArrayList<Avatar> getAvatares(){return avatares;}

    public ArrayList<Integer> getVeces(){return veces;}



    public Casilla (String nombre, int posicion){
        this.nombre=nombre;
        this.posicion=posicion;
        this.avatares= new ArrayList<>();
        this.veces= new ArrayList<>();
    }

    public boolean estaAvatar(Avatar av){
        for (int i=0; i<avatares.size(); i++){
            if(avatares.get(i).equals(av)){
                return true;
            }
        }
        return false;
    }

    public void añadirVeces(int a, int b){
        for (int i = 0; i < a; i++){
            this.veces.add(i,b);
        }
    }
    public int frecuenciaVisita(Usuario user){
        return veces.get(user.getAv().getNumero());
    }

    public String casillaavatar(){
        String av = new String();
        if(!this.avatares.isEmpty()){
            av = "&";
            for(int i = 0; i < avatares.size(); i++){
                av += this.avatares.get(i).getSymbol();
            }
        }

        String valor = String.format("%-7s%7s",nombre,av);
        return valor;
    }
    public abstract void activarCasilla(Usuario user, int nDados, Parking p, Tablero t);
    public  String toString(){
        String s="";
        s+= "Nombre: "+ this.nombre + "\n";
        s+= "Avatares: ";
        for(int i=0; i<this.avatares.size(); i++){
            s+= this.avatares.get(i).getJugador().getNombre() + ",   ";
        }
        s+="\n";

        return s;
    }

}

