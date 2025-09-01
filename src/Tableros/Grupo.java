package Tableros;

import Excepciones.FR.Construccion.E_Casas;
import Excepciones.FR.Construccion.E_Hoteles;
import Excepciones.FR.Construccion.E_Piscinas;
import Excepciones.FR.Construccion.E_Pistas;
import Interfaces.Consola;
import Interfaces.ConsolaNormal;
import Tableros.Edificios.*;
import Tableros.Propiedades.*;
import Usuarios.Avatares.Avatar;
import Usuarios.Avatares.Usuario;
import java.util.ArrayList;

public class Grupo {
    private ArrayList<Propiedad> propiedades;
    private ArrayList<Edificio> edificios; //TYSolarX: T es el tipo, Y es el número y X es el solar
    private String color;
    private double valorGrupo;
    private int casas;
    private int hoteles;
    private int piscinas;
    private int pistas;
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //GETTERS
    public ArrayList<Propiedad> getPropiedades() {
        return propiedades;
    }
    public String getColor() {
        return color;
    }
    public double getValorGrupo() {
        return valorGrupo;
    }
    public int maximo;
    public int getCasas() {
        return casas;
    }
    public int getHoteles() {
        return hoteles;
    }
    public int getPiscinas() {
        return piscinas;
    }
    public int getPistas() {
        return pistas;
    }
    public ArrayList<Edificio> getEdificios() {
        return edificios;
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //CONSTRUCTORES
    //Constructor de Solares
    public Grupo (String color, Usuario banca, int precio, ArrayList<Propiedad> propiedades){
        this.color=color;
        this.edificios = new ArrayList<>();
        this.propiedades= propiedades;
        if(this.propiedades.size()==2){
            this.maximo=2;
        }else{
            this.maximo=3;
        }
        casas = 0;
        hoteles = 0;
        piscinas = 0;
        pistas = 0;

        for (int i = 0; i < propiedades.size(); i++){
            banca.getPropiedades().add(propiedades.get(i));
        }
        valorGrupo = precio;
    }
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //SETTERS
    public void setPropiedades(ArrayList<Propiedad> p){
        this.propiedades=p;
        setValorGrupo();
    }
    public void setCasas(int casas) {
        this.casas = casas;
    }
    public void setHoteles(int hoteles) {
        this.hoteles = hoteles;
    }
    public void setPiscinas(int piscinas) {
        this.piscinas = piscinas;
    }
    public void setPistas(int pistas) {
        this.pistas = pistas;
    }
    public void setValorGrupo(){
        this.valorGrupo=0;
        for (int i=0; i<this.propiedades.size(); i++) {
            this.valorGrupo += this.propiedades.get(i).getValor();
        }
    }
    public void setEdificios(ArrayList<Edificio> edificios) {
        this.edificios = edificios;
    }

    /*NOTAS
        - No consideramos necesaria la implementación de un metodo toString para el grupo, puesto que el usuario nunca
        va a tener la necesidad de acceder a los valores contenidos en el grupo.
        */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public Boolean siConstruirCasa(Avatar avatar, String casilla) {
        if (this.color.equals("Negro") || this.color.equals("Cian") || this.color.equals("Rosa") || this.color.equals("Naranja") || this.color.equals("Rojo") || this.color.equals("Marron") || this.color.equals("Verde") || this.color.equals("Azul")){
            if (!((this.casas + 1 > 4) ||(this.casas + 1 >= maximo && ((this.hoteles == maximo || this.piscinas == maximo || this.pistas == maximo)) || (this.casas + 1 + this.hoteles + this.piscinas + this.pistas >= maximo*4)))){
                //Mientras no se de que el número de casas es el máximo y uno del resto de tipos sea el máximo, se va a poder construir una casa
                if (avatar.getPosicion().getNombre().equals(casilla)) {
                    if (avatar.getPosicion().getVeces().get(avatar.getJugador().getNumero()) >= 2) {
                        return true;
                    } else if (avatar.getJugador().propGrupo(this)) {
                        return true;
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }else{
            return false;
        }
    }
    public int nPropiedadesGrupo(Usuario user){
        int c=0;
        for (int i=0; i<this.propiedades.size(); i++){
            if(this.propiedades.get(i).perteneceAJugador(user)){
                c++;
            }
        }
        return c;
    }
    public Boolean siConstruirHotel(Avatar avatar, String casilla) {
        if (this.color.equals("Negro") || this.color.equals("Cian") || this.color.equals("Rosa") || this.color.equals("Naranja") || this.color.equals("Rojo") || this.color.equals("Marron") || this.color.equals("Verde") || this.color.equals("Azul")) {
            if (!((this.hoteles + 1 == maximo || this.hoteles + 1 >= maximo*4) && ((this.casas - 4 == maximo || this.piscinas == maximo || this.pistas == maximo) || (this.casas - 4 + this.hoteles + 1 + this.piscinas + this.pistas >= maximo*4)))) {
                if (avatar.getPosicion().getNombre().equals(casilla)) {
                    if (avatar.getJugador().getPropiedades().contains(avatar.getPosicion())) {
                        Solar p = (Solar) avatar.getPosicion();
                        if (p.getCasas().size() >= 4) {
                            return true;
                        } else {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }

        }else{
            return false;
        }
    }

    public Boolean siConstruirPiscnia(Avatar avatar, String casilla) {
        if (this.color.equals("Negro") || this.color.equals("Cian") || this.color.equals("Rosa") || this.color.equals("Naranja") || this.color.equals("Rojo") || this.color.equals("Marron") || this.color.equals("Verde") || this.color.equals("Azul")) {
            if (!((this.piscinas + 1 >= maximo || this.piscinas + 1 >= maximo*4) && ((this.hoteles == maximo || this.casas == maximo || this.pistas == maximo) || (this.casas + this.hoteles + this.piscinas + 1 + this.pistas >= maximo*4)))) {
                if (avatar.getPosicion().getNombre().equals(casilla)) {
                    Solar s = (Solar) avatar.getPosicion();
                    if (avatar.getJugador().getPropiedades().contains(s)) {
                        if ((s.getCasas().size() >= 2) && (s.getHoteles().size() >= 1)) {
                            return true;
                        } else {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }else{
            return false;
        }
    }

    public Boolean siConstruirPistaDeporte(Avatar avatar, String casilla) {
        if (this.color.equals("Negro") || this.color.equals("Cian") || this.color.equals("Rosa") || this.color.equals("Naranja") || this.color.equals("Rojo") || this.color.equals("Marron") || this.color.equals("Verde") || this.color.equals("Azul")) {
            if (!((this.pistas + 1 >= maximo || this.pistas + 1 >= maximo*4) && ((this.hoteles == maximo || this.piscinas == maximo || this.casas == maximo) || (this.casas  + this.hoteles + this.piscinas + this.pistas + 1 >= maximo*4)))) {
                if (avatar.getPosicion().getNombre().equals(casilla)) {
                    Solar s = (Solar) avatar.getPosicion();
                    if (avatar.getJugador().getPropiedades().contains(s)) {
                        if (s.getHoteles().size() >= 2) {
                            return true;
                        } else {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }else{
            return false;
        }
    }

    public void construirCasa(Avatar avatar, String casilla, Usuario banco) throws E_Casas {
        if (siConstruirCasa(avatar,casilla)) {
            Solar s = (Solar) avatar.getPosicion();
            avatar.getJugador().transeferirDinero(avatar.getJugador(), banco, s.getValorCasa());
            if(!avatar.getJugador().getBancarrota()){
                Casa casa = new Casa("C"+avatar.getPosicion().getNombre()+avatar.getJugador().getCasas().size(), s.getValorCasa());
                avatar.getJugador().getCasas().add(casa);
                s.getCasas().add(casa);
                this.setCasas(this.getCasas() + 1);
                avatar.getJugador().setDinertoInvertido(s.getValorCasa());
                Juego.consolaNormal.imprimir("El usuario "+avatar.getJugador().getNombre()+", ha construido una casa en "+casilla);
            }else{
                E_Casas c = new E_Casas("El usuario no puede construir una casa al estar en bancarrota\n");
                throw c;
            }
        }else{
            E_Casas c = new E_Casas("El usuario no puede construir una casa\n");
            throw c;
        }
    }

    public void construirHotel(Avatar avatar, String casilla,Usuario banco) throws E_Hoteles{
        Solar s = (Solar) avatar.getPosicion();
        if (siConstruirHotel(avatar,casilla)) {
            avatar.getJugador().transeferirDinero(avatar.getJugador(), banco, s.getValorHotel());
            if(!avatar.getJugador().getBancarrota()){

                Hotel hotel = new Hotel("H"+avatar.getPosicion().getNombre()+avatar.getJugador().getHoteles().size(), s.getValorHotel());
                avatar.getJugador().getHoteles().add(hotel);
                s.getHoteles().add(hotel);
                this.setHoteles(this.getHoteles() + 1);

                this.setHoteles(this.getHoteles() + 1);
                int contador = 0;
                while(contador != 4){
                    for(int i = 0; i < this.getPropiedades().size(); i++){
                        if(avatar.getJugador().getPropiedades().contains(this.getPropiedades().get(i))){
                            Solar p = (Solar) this.getPropiedades().get(i);
                            if(!p.getCasas().isEmpty() && contador < 4){
                                Juego.consolaNormal.imprimir("Se ha quitado la casa "+p.getCasas().get(0).getId());
                                avatar.getJugador().getCasas().remove(p.getCasas().get(0));
                                p.getCasas().remove(0);
                                contador += 1;
                            }
                        }
                    }
                }
                this.setCasas(this.getCasas() - 4);
                avatar.getJugador().setDinertoInvertido(s.getValorHotel());
                Juego.consolaNormal.imprimir("El usuario "+avatar.getJugador().getNombre()+", ha construido un hotel en "+casilla);
            }else {
                E_Hoteles h = new E_Hoteles("El usuario no puede construir un hotel al estar en bancarrota\n");
                throw h;
            }
        }else {
            E_Hoteles h = new E_Hoteles("El usuario no puede construir una piscina en este momento\n");
            throw h;
        }
    }

    public void construirPiscina(Avatar avatar, String casilla,Usuario banco) throws E_Piscinas {
        Solar s = (Solar) avatar.getPosicion();

        if (siConstruirPiscnia(avatar, casilla)) {
            avatar.getJugador().transeferirDinero(avatar.getJugador(), banco, s.getValorPiscina());

            if (!avatar.getJugador().getBancarrota()) {
                Piscina piscina = new Piscina("P" + avatar.getPosicion().getNombre() + avatar.getJugador().getPiscinas().size(), s.getValorPiscina());
                avatar.getJugador().getPiscinas().add(piscina);
                s.getPiscinas().add(piscina);
                this.setPiscinas(this.getPiscinas() + 1);
                avatar.getJugador().setDinertoInvertido(s.getValorHotel());

                this.setPiscinas(this.getPiscinas() + 1);
                int contador = 0;
                while (contador != 4) {
                    for (int i = 0; i < this.getPropiedades().size(); i++) {
                        if (avatar.getJugador().getPropiedades().contains(this.getPropiedades().get(i))) {
                            Solar p = (Solar) this.getPropiedades().get(i);
                            if (p.getHoteles().size() >= 2 && contador < 4) {
                                contador += 1;
                            }
                        }
                    }
                }
                avatar.getJugador().setDinertoInvertido(s.getValorPiscina());

                Juego.consolaNormal.imprimir("El usuario " + avatar.getJugador().getNombre() + ", ha construido una piscina en " + casilla);
            }else {
                E_Piscinas p = new E_Piscinas("El usuario no puede construir una piscina al estar en bancarrota\n");
                throw p;
            }
        }else {
            E_Piscinas p = new E_Piscinas("El usuario no puede construir una piscina en este momento\n");
            throw p;
        }
    }


    public void construirPistaDeporte(Avatar avatar, String casilla,Usuario banco) throws E_Pistas {
        Solar s = (Solar) avatar.getPosicion();
        if (siConstruirPistaDeporte(avatar,casilla)) {
            avatar.getJugador().transeferirDinero(avatar.getJugador(), banco, s.getValorPistaDeporte());

            if(!avatar.getJugador().getBancarrota()){
                PistaDeporte pista=new PistaDeporte("PD"+avatar.getPosicion().getNombre()+avatar.getJugador().getPistas().size(), s.getValorPistaDeporte());
                avatar.getJugador().getPistas().add(pista);
                s.getPistaDeportes().add(pista);
                this.setPistas(this.getPistas() + 1);

                this.setPistas(this.getPistas() + 1);
                int contador = 0;

                Juego.consolaNormal.imprimir("El usuario "+avatar.getJugador().getNombre()+", ha construido una pista de deporte en "+casilla);
            }else{
                E_Pistas e = new E_Pistas("El usuario no puede construir una pista al estar en bancarrota\n");
                throw e;
            }
        }else{
            E_Pistas e = new E_Pistas("El usuario no puede construir una pista en este momento\n");
            throw e;
        }
    }

}
