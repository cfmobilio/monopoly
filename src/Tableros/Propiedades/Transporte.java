package Tableros.Propiedades;
import Interfaces.ConsolaNormal;
import Tableros.Juego;
import Tableros.Parking;
import Tableros.Tablero;
import Usuarios.Avatares.Usuario;

public class Transporte extends Propiedad{

    public Transporte(String nombre, int posicion, float precio, float alquiler , Usuario banco){
        super(nombre, posicion, precio, alquiler, banco);
    }
    public void alquiler(Usuario user, int nDados){
        float n=0;
        user.transeferirDinero(user, this.getPropietario(), this.getAlquiler()*(this.getGrupo().nPropiedadesGrupo(this.getPropietario()))/4);
        this.setRentabilidad(this.getAlquiler()*(this.getGrupo().nPropiedadesGrupo(this.getPropietario()))/4);
        user.setPagoAlquileres(this.getAlquiler()*(this.getGrupo().nPropiedadesGrupo(this.getPropietario()))/4);
        this.getPropietario().setCobreAlquileres(this.getAlquiler()*(this.getGrupo().nPropiedadesGrupo(this.getPropietario()))/4);
    }

    public void activarCasilla(Usuario user, int nDados, Parking p, Tablero t){
        if(this.perteneceAOtro(user)){
            if(exento(user, this.getPropietario())){
                Juego.consolaNormal.imprimir("Queda exento de pagos por un trato\n");
            }else{
                alquiler(user, 0);
                Juego.consolaNormal.imprimir("No queda exento\n");
            }

        }
    }

    @Override
    public String toString() {

        String toString = "Tipo: Transporte\n";
        toString+= super.toString();
        return toString;

    }

}
