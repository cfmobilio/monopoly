package Tableros;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

import Interfaces.ConsolaNormal;
import Tableros.Cartas.*;
import Usuarios.Avatares.Usuario;

public class AccionSuerte extends Accion{
    private ArrayList<CartaSuerte> Cartas;

    public AccionSuerte(String nombre, int posicion,ArrayList<CartaSuerte> CartasS){
        super(nombre, posicion);
        this.Cartas=CartasS;
    }

    public void activarCasilla(Usuario user, int nDados, Parking p, Tablero t){
        Scanner scan = new Scanner(System.in);
        this.barajar_cartas();
        Juego.consolaNormal.imprimir(user.getNombre() + ", elige una carta: ");
        int v = scan.nextInt();

        if (v > 6 || 1 > v ) {
            while (v > 6 || 1 > v) {
                Juego.consolaNormal.imprimir("Tienes que escoger un valor entre el 1 y el 6.\n");
                Juego.consolaNormal.imprimir(user.getNombre() + ", elige una carta: ");
                v = Integer.parseInt(scan.nextLine());
            }
        }
        this.Cartas.get(v).accion(user, t.getBanco(), t.getAvatares(), p, t);
    }

    public void barajar_cartas() {
        ArrayList<CartaSuerte> aux = new ArrayList();
        while (!this.Cartas.isEmpty()) {
            int t = this.Cartas.size();
            int n = (int) Math.random() * t;
            aux.add((this.Cartas.get(n)));
            this.Cartas.remove(n);
        }
        this.Cartas.addAll(aux);
    }

    @Override
    public String toString(){
        String s= "Tipo: Accion de Suerte\n";
        s+=super.toString();
        return s;
    }
}
