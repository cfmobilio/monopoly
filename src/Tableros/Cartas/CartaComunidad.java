package Tableros.Cartas;
import Tableros.*;
import Usuarios.Avatares.Avatar;
import Usuarios.Avatares.Usuario;
import Interfaces.ConsolaNormal;
import Tableros.Tablero;
import java.util.ArrayList;

public class CartaComunidad extends Carta {
    private String descripcion;

    public CartaComunidad(int indice) {
        super(indice, "C");
        switch(indice){
            case 1:
                this.descripcion = "Alquilas a tus compañeros una villa en Cannes durante una semana. Paga 200 K por jugador\n";
                break;
            case 2:
                this.descripcion = "Paga 500 K por un fin de semana en un balneario de 5 estrellas\n";
                break;
            case 3:
                this.descripcion = "Te investigan por fraude de identidad. Ve a Cárcel. Ve directamente sin pasar por la casilla de Salida y sin cobrar los 2 M\n";
                break;
            case 4:
                this.descripcion = "Paga 10 M por invitar a todos tus amigos a un viaje a León\n";
                break;
            case 5:
                this.descripcion = "Tu compañía de Internet obtiene beneficios. Recibe 2000000\n";
                break;
            case 6:
                this.descripcion = "Devolución de Hacienda. Cobra 500 K\n";
                break;
            default:
                Juego.consolaNormal.imprimir("Error, no existe carta con ese indice");
                break;
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////
    //GETTERS
    public String getDescripcion() {
        return descripcion;
    }

    public void accion(Usuario usuario, Usuario banco, ArrayList<Avatar> avatares,Parking parking,Tablero tablero){
        switch (indice) {
            case 1:
                //"Alquilas a tus compañeros una villa en Cannes durante una semana. Paga 200 K por jugador\n";
                Juego.consolaNormal.imprimir(getDescripcion());
                for (int i = 0; i < avatares.size(); i++) {
                    if (!(avatares.get(i).getJugador().equals(usuario))) {
                        usuario.transeferirDinero(usuario,avatares.get(i).getJugador(), 200000);
                    }
                }
                break;
            case 2:
                //"Paga 500 K por un fin de semana en un balneario de 5 estrellas\n";
                Juego.consolaNormal.imprimir(getDescripcion());
                usuario.transeferirDinero(usuario,banco,500000);
                usuario.setPagoTasasImpuestos(500000);
                parking.setBote(parking.getBote()+ 500000);
                break;
            case 3:
                //"Te investigan por fraude de identidad. Ve a Cárcel. Ve directamente sin pasar por la casilla de Salida y sin cobrar los 2 M\n";
                Juego.consolaNormal.imprimir(getDescripcion());
                tablero.mandarcarcel(usuario);
                break;
            case 4:
                //"Paga 10 M por invitar a todos tus amigos a un viaje a León\n";
                Juego.consolaNormal.imprimir(getDescripcion());
                usuario.transeferirDinero(usuario,banco,10000000);
                //usuario.setFortuna(usuario.getFortuna() - 10000000);
                parking.setBote(parking.getBote()+10000000);
                break;
            case 5:
                //"Tu compañía de Internet obtiene beneficios. Recibe 2000000\n";
                Juego.consolaNormal.imprimir(getDescripcion());
                usuario.transeferirDinero(usuario,banco,2000000);
                //usuario.setFortuna(usuario.getFortuna() + 2000000);
                break;
            case 6:
                //"Devolución de Hacienda. Cobra 500 K\n";
                Juego.consolaNormal.imprimir(getDescripcion());
                usuario.transeferirDinero(usuario,banco,500000);
                //usuario.setFortuna(usuario.getFortuna() + 500000);
                break;
            default:
                Juego.consolaNormal.imprimir("Error, no existe carta con ese indice");
                break;
        }
    }

}
