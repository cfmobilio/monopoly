package Tratos;

import Tableros.Propiedades.Propiedad;
import Usuarios.Avatares.Usuario;

public class Trato {
    private String id;
    private Usuario origen;
    private Usuario destinatario;
    private Propiedad propiedad1;
    private Propiedad propiedad2;
    private Propiedad propiedad3;
    private int nturnos;
    private float cantidad_dinero_dar;
    private float cantidad_dinero_recibir;
    private String descripcion;
    private boolean estado;
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//SETTERS:
    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    public void setNturnos(int n){this.nturnos=n;}
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//GETTERS:
    public Usuario getOrigen(){return origen;}
    public String getId(){return id;}
    public int getNturnos(){return nturnos;}
    public Usuario getDestinatario() {
        return destinatario;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public float getCantidad_dinero_dar() {
        return cantidad_dinero_dar;
    }
    public float getCantidad_dinero_recibir() {
        return cantidad_dinero_recibir;
    }
    public Propiedad getPropiedad1() {
        return propiedad1;
    }
    public Propiedad getPropiedad2() {
        return propiedad2;
    }
    public Propiedad getPropiedad3() {
        return propiedad3;
    }
    public boolean isEstado() {
        return estado;
    }


////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//FUNCIONALIDADES:
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//CONSTRUCTORES

    public Trato(Usuario origen, Propiedad propiedad1, Propiedad propiedad2, Usuario usuario){
        this.origen=origen;
        this.id = "trato"+usuario.getTratos().size();
        this.propiedad1 = propiedad1;
        this.propiedad2 = propiedad2;
        this.descripcion = usuario.getNombre()+", ¿te doy "+propiedad1.getNombre()+" y tú me das "+propiedad2.getNombre()+"?\n";
        this.destinatario = usuario;
        this.propiedad3=null;
        this.cantidad_dinero_dar=0;
        this.cantidad_dinero_recibir=0;
        this.nturnos=0;
        this.estado=false;
    }
    public Trato(Usuario origen,Propiedad propiedad1, float cantidad_dinero, Usuario usuario){
        this.origen=origen;
        this.id = "trato"+usuario.getTratos().size();
        this.propiedad1 = propiedad1;
        this.propiedad2 = null;
        this.cantidad_dinero_recibir = cantidad_dinero;
        this.cantidad_dinero_dar=0;
        this.descripcion = usuario.getNombre()+", ¿te doy "+propiedad1.getNombre()+" y tú me das "+cantidad_dinero+"?\n";
        this.destinatario = usuario;
        this.propiedad3=null;
        this.nturnos=0;
        this.estado=false;
    }
    public Trato(Usuario origen,float cantidad_dinero, Propiedad propiedad1, Usuario usuario){
        this.origen=origen;
        this.id = "trato"+usuario.getTratos().size();
        this.propiedad2 = propiedad1;
        this.cantidad_dinero_dar = cantidad_dinero;
        this.descripcion = usuario.getNombre()+", ¿te doy "+propiedad1.getNombre()+" y tú me das "+cantidad_dinero+"?\n";
        this.destinatario = usuario;
        this.nturnos=0;
        this.propiedad1=null;
        this.propiedad3=null;
        this.cantidad_dinero_recibir=0;
        this.estado=false;
    }
    public Trato(Usuario origen,Propiedad propiedad1, Propiedad propiedad2, float cantidad_dinero, Usuario usuario){
        this.origen=origen;
        this.id = "trato"+usuario.getTratos().size();
        this.descripcion = usuario.getNombre()+", ¿te doy "+propiedad1.getNombre()+" y tú me das "+cantidad_dinero+" y "+propiedad2.getNombre()+"?\n";
        this.cantidad_dinero_recibir = cantidad_dinero;
        this.propiedad1 = propiedad1;
        this.propiedad2 = propiedad2;
        this.propiedad3=null;
        this.cantidad_dinero_dar=0;
        this.nturnos=0;
        this.destinatario=usuario;
        this.estado=false;

    }
    public Trato(Usuario origen,Propiedad propiedad1, float cantidad_dinero, Propiedad propiedad2, Usuario usuario){
        this.origen=origen;
        this.destinatario=usuario;
        this.id = "trato"+usuario.getTratos().size();
        this.descripcion = usuario.getNombre()+", ¿te doy "+propiedad1.getNombre()+" y "+cantidad_dinero+" y tú me das "+propiedad2.getNombre()+"?\n";
        this.cantidad_dinero_dar = cantidad_dinero;
        this.cantidad_dinero_recibir=0;
        this.propiedad1 = propiedad1;
        this.propiedad2 = propiedad2;
        this.propiedad3=null;
        this.nturnos=0;
        this.estado=false;
    }
    public Trato(Usuario origen,Propiedad propiedad1, Propiedad propiedad2, Propiedad propiedad3, int turnos,Usuario usuario){
        this.origen=origen;
        this.destinatario = usuario;
        this.id = "trato"+usuario.getTratos().size();
        this.descripcion = usuario.getNombre()+", ¿te doy "+propiedad1.getNombre()+" y tú me das "+propiedad2.getNombre()+"y no pago alquiler en "+propiedad3.getNombre()+" durante "+turnos+" turnos?\n";
        this.propiedad1 = propiedad1;
        this.propiedad2 = propiedad2;
        this.propiedad3 = propiedad3;
        this.nturnos=turnos;
        this.cantidad_dinero_recibir = 0;
        this.cantidad_dinero_dar = 0;
        this.estado=false;
    }

    public String toString(){
        String s="";
        s+= "ID: " + this.id + "\n";
        s+= "El usuario " + this.origen.getNombre() + " ha ofrecido a " + this.destinatario.getNombre() + " ";
        if(!(propiedad1==null)){
            s+= "la propiedad " + this.propiedad1.getNombre();
            if(cantidad_dinero_dar!=0){
                s+=" y " + cantidad_dinero_dar + " dinero ";
            }
        }
        if (cantidad_dinero_dar!=0){
            s+= cantidad_dinero_dar + " dinero ";
        }
        s+= " por ";
        if(!(propiedad2==null)){
            s+= "la propiedad " + this.propiedad2.getNombre();
            if(cantidad_dinero_recibir!=0){
                s+=" y " + cantidad_dinero_recibir + " dinero ";
            }
        }
        if (cantidad_dinero_recibir!=0){
            s+= cantidad_dinero_recibir + " dinero ";
        }
        if (!(propiedad3==null)){
            s+= " y que la propiedad " + propiedad3.getNombre() + " quede exenta de pago de alquiler por " + nturnos + " turnos\n";
        }
        s+= "Estado del trato: " + this.estado + "\n";

        return s;

    }
}
