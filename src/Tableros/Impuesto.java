package Tableros;
import Excepciones.FR.Dinero;
import Usuarios.Avatares.*;
public class Impuesto extends Casilla{
    float apagar;
    public Impuesto(String nombre, int posicion, float apagar){
        super(nombre, posicion);
        this.apagar=apagar;
    }

    public void setApagar(float apagar) {
        this.apagar = apagar;
    }
    public float getApagar() {
        return apagar;
    }

    public void activarCasilla(Usuario user, int nDados, Parking p, Tablero t){
        try{
            user.setFortuna(user.getFortuna()-apagar);
            Juego.consolaNormal.imprimir("El usuario "+user.getNombre()+" ha pagado "+apagar+" tras caer en la casilla de impuestos "+getNombre());
            user.setPagoTasasImpuestos(user.getPagoTasasImpuestos() + apagar);
            p.setBote(p.getBote()+apagar);
        }catch (Dinero d){
            Juego.consolaNormal.imprimir(d.getMessage());
        }

    }

    @Override
    public String toString() {
        String toString = """
                tipo : Impuesto
                apagar : %f
                """.formatted(this.apagar);
        if (this.getAvatares()!=null){
            toString += "\njugadores: ";
            for (int i = 0; i < this.getAvatares().size(); i++){
                toString+=this.getAvatares().get(i).getJugador().getNombre();
            }
        }
        return toString;

    }
}
