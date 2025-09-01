package Tableros.Propiedades;
import Excepciones.AI.Posicion;
import Excepciones.AI.Propiedad.E_Propiedad;
import Excepciones.FR.Dinero;
import Interfaces.ConsolaNormal;

import Interfaces.ConsolaNormal;
import Tableros.Casilla;
import Tableros.Grupo;
import Tableros.Parking;
import Tableros.Tablero;
import Usuarios.Avatares.Usuario;

public abstract class Propiedad extends Casilla {
    private Grupo grupo;
    private Usuario propietario;
    private boolean hipotecado;
    private float valor;
    private float alquiler;
    private float rentabilidad;
    private static ConsolaNormal consolaNormal = new ConsolaNormal();


    public Grupo getGrupo(){return grupo;}

    public Usuario getPropietario(){return propietario;}

    public boolean getHipotecado(){return hipotecado;}

    public float getValor(){return valor;}

    public float getAlquiler(){return alquiler;}

    public float getRentabilidad(){return rentabilidad;}

    public void setGrupo(Grupo g){this.grupo=g;}

    public void setProtpietario(Usuario usuario2) {
        this.propietario = usuario2;
    }

    public void setValor(float nuevo){
        this.valor=valor;
    }

    public void setHipotecado(boolean nuevo){
        this.hipotecado=nuevo;
    }

    public void setAlquiler(float nuevo){
        this.alquiler= nuevo;
    }

    public void setRentabilidad(float cantidad){
        this.rentabilidad+=cantidad;
    }
    public Propiedad (String nombre, int posicion, float valor, float alquiler , Usuario banco){
        super(nombre, posicion);
        this.valor=valor;
        this.alquiler=alquiler;
        this.rentabilidad=0;
        this.propietario=banco;

    }

    public boolean perteneceAJugador(Usuario user){
        if(user.equals(this.propietario)){
            return true;
        }else{
            return false;
        }
    }

    public boolean perteneceAOtro(Usuario user){
        if(this.propietario.getNombre().equals("Banco")|| user.equals(this.propietario)){
            return false;
        }else{
            return true;
        }
    }
    public void comprarPropiedad(Usuario banco, Usuario user, String nombreCasilla) throws Posicion, E_Propiedad,Dinero {
        ConsolaNormal consola= new ConsolaNormal();
        if (banco.getPropiedades().contains(this)) {
            if(user.getAv().getPosicion().getNombre().equals(nombreCasilla)){
                if (user.getFortuna() >= this.valor) {
                    propietario = user;
                    banco.getPropiedades().remove(this);
                    user.getPropiedades().add(this);

                    user.transeferirDinero(user,banco,this.getValor());
                    consola.imprimir("El jugador "+user.getNombre()+" compra la casilla "+nombreCasilla+" por "+this.valor+". Su fortuna actual es de "+user.getFortuna()+"\n");
                }else {
                    Dinero d = new Dinero("El usuario "+user.getNombre()+" no puede comprar esta propiedad por falta de fondos\n");
                    throw d;
                }
            }else{
                Posicion p = new Posicion("El usuario "+user.getNombre()+" no puede comprar esta propiedad por que la posición en la que se encuentra no corresponde a la de la propiedad\n");
                throw p;
            }
        } else {
            E_Propiedad e = new E_Propiedad("\n No se puede comprar, el banco no tiene la propiedad \n");
            throw e;
        }
    }

    public float valor(){
        return this.valor;
    }

    public abstract void alquiler(Usuario user, int nDados);

    public abstract void activarCasilla(Usuario user, int nDados, Parking p, Tablero t);

    public boolean exento(Usuario user, Usuario propiertario){
        for(int i=0; i<propiertario.getTratos().size(); i++){
            if((propiertario.getTratos().get(i).getPropiedad3().equals(this))&& (propiertario.getTratos().get(i).isEstado()) && (propiertario.getTratos().get(i).getNturnos()>0) && (propiertario.getTratos().get(i).getOrigen().equals(user))){
                return true;
            }
        }
        return false;
    }
    public void incrementarValorPropiedad(Propiedad propiedad) {
        propiedad.valor += (float) (propiedad.valor * 0.05);
    }

    @Override
    public String toString(){
        String s = super.toString();
        s+= "Propietario: " + this.propietario.getNombre() + "\n";
        s+= "Grupo: " + this.grupo.getColor() + "\n";
        s+= "Valor: "+ this.valor + "\n";
        s+= "Alquiler: " + this.alquiler + "\n";
        if(this.hipotecado){
            s+= "Esta hipotecado \n";
        }
        return s;
    }
}
