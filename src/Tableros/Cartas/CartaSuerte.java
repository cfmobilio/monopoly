package Tableros.Cartas;
import Tableros.Casilla;
import Tableros.Juego;
import Tableros.Parking;
import Tableros.Tablero;
import Usuarios.Avatares.Avatar;
import Usuarios.Avatares.Usuario;
import java.util.ArrayList;
import Interfaces.ConsolaNormal;

public class CartaSuerte extends Carta {
    private String descripcion;

    public CartaSuerte(int indice) {
        super(indice, "S");
        switch (indice){
            case 1:
                this.descripcion = "El aumento del impuesto sobre bienes inmuebles afecta a todas tus propiedades. Paga por casa 400 K, por hotel 1,15M, por piscina 200 K y por pista de deportes 750 K\n";
                break;
            case 2:
                this.descripcion = "Has sido elegido presidente de la junta directiva. Paga a cada jugador 250 K\n";
                break;
            case 3:
                this.descripcion = "Paga 1,5 M por la matricula del colegio privado\n";
                break;
            case 4:
                this.descripcion = "Beneficio por la venta de tus acciones. Recibe 1,5M\n";
                break;
            case 5:
                this.descripcion = "Hora punta del trafico, retrocede 3 casillas\n";
                break;
            case 6:
                this.descripcion = "Te multan por usar el movil mientras conduces. Paga 150 K\n";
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

    public void accion(Usuario usuario, Usuario banco, ArrayList<Avatar> avatares, Parking parking, Tablero tablero){
        switch (indice) {
            case 1:
                //"El aumento del impuesto sobre bienes inmuebles afecta a todas tus propiedades. Paga por casa 400 K, por hotel 1,15M, por piscina 200 K y por pista de deportes 750 K\n";
                float apagar = 0;
                Juego.consolaNormal.imprimir(getDescripcion());
                apagar = usuario.getCasas().size() * 400000 + usuario.getHoteles().size() * 1150000 + usuario.getPiscinas().size() * 200000 + usuario.getPistas().size() * 750000;
                usuario.transeferirDinero(usuario, banco, apagar);
                usuario.setPagoTasasImpuestos(apagar);
                parking.setBote(parking.getBote() + apagar);
                break;
            case 2:
                //"Has sido elegido presidente de la junta directiva. Paga a cada jugador 250 K\n";
                Juego.consolaNormal.imprimir(getDescripcion());
                for (int i = 0; i < avatares.size(); i++) {
                    if (!(avatares.get(i).getJugador().equals(usuario))) {
                        usuario.transeferirDinero(usuario,avatares.get(i).getJugador(), 250000);
                        usuario.setPagoTasasImpuestos(250000);
                        parking.setBote(parking.getBote() + 250000);
                    }
                }
                break;
            case 3:
                //"Paga 1,5 M por la matricula del colegio privado\n";
                Juego.consolaNormal.imprimir(getDescripcion());
                usuario.transeferirDinero(usuario, banco, 1500000);
                //usuario.setFortuna(usuario.getFortuna() - 1500000);
                usuario.setPagoTasasImpuestos(1500000);
                parking.setBote(parking.getBote() + 1500000);
                break;
            case 4:
                //"Beneficio por la venta de tus acciones. Recibe 1,5M\n";
                Juego.consolaNormal.imprimir(getDescripcion());
                usuario.transeferirDinero(usuario, banco, 1500000);
                //usuario.setFortuna(usuario.getFortuna() + 1500000);
                break;
            case 5:
                //"Hora punta del trafico, retrocede 3 casillas\n";
                Juego.consolaNormal.imprimir(getDescripcion());
                tablero.moverse(usuario.getAv(), -3);
                break;
            case 6:
                //"Te multan por usar el movil mientras conduces. Paga 150 K\n";
                Juego.consolaNormal.imprimir(getDescripcion());
                usuario.transeferirDinero(usuario, banco, 1500000);
                //usuario.setFortuna(usuario.getFortuna() - 150000);
                usuario.setPagoTasasImpuestos(150000);
                parking.setBote(parking.getBote() + 150000);
                break;
            default:
                Juego.consolaNormal.imprimir("Error, no existe carta con ese indice");
                break;
        }
    }
}