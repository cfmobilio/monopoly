package Tableros.Propiedades;
import Interfaces.ConsolaNormal;
import Tableros.Parking;
import Tableros.Tablero;
import Usuarios.Avatares.Usuario;


public class Servicio extends Propiedad{


    public Servicio (String nombre, int posicion, float valor, float alquiler , Usuario banco){
        super(nombre, posicion, valor, alquiler, banco);
    }

    public void alquiler(Usuario user, int nDados){

        switch (this.getGrupo().nPropiedadesGrupo(this.getPropietario())){
            case 1:
                user.transeferirDinero(user, this.getPropietario(), 4*nDados);
                user.setPagoAlquileres(4*nDados);
                this.getPropietario().setCobreAlquileres(4*nDados);
                break;
            case 2:
                user.transeferirDinero(user, this.getPropietario(), 10*nDados);
                user.setPagoAlquileres(10*nDados);
                this.getPropietario().setCobreAlquileres(10*nDados);
                break;
            }
    }

    public void activarCasilla(Usuario user, int nDados, Parking p, Tablero t){
        ConsolaNormal consolaNormal = new ConsolaNormal();
        if(this.perteneceAOtro(user)){
            if(exento(user, this.getPropietario())){
                consolaNormal.imprimir("Queda exento de pagos por un trato\n");
            }else{
                alquiler(user, nDados);
                consolaNormal.imprimir("No queda exento\n");
            }
        }
    }

    @Override
    public String toString() {
        String s = "";
        s+= "Tipo: Servicio\n";
        s+= super.toString();
        return s;
    }
}
