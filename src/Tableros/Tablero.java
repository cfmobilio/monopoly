package Tableros;
import Excepciones.FR.Dinero;
import Interfaces.Comando;
import Interfaces.ConsolaNormal;
import java.util.ArrayList;
import java.util.Scanner;
import Tableros.Cartas.Carta;
import Tableros.Cartas.CartaSuerte;
import Tableros.Cartas.CartaComunidad;
import Tableros.Propiedades.Propiedad;
import Tableros.Propiedades.Solar;
import Tableros.Propiedades.Servicio;
import Tableros.Propiedades.Transporte;
import Usuarios.Avatares.Usuario;
import Usuarios.Avatares.Avatar;

public class Tablero {
    //Las dimensiones del tablero son '11x11'
    private ArrayList<ArrayList<Casilla>> lados; //En cada lado tendremos un conjunto de casillas, distribuidas de cierta manera
    private Usuario banco;
    private ArrayList<Avatar> avatares;
    private ArrayList<Grupo> grupos;
    private static ConsolaNormal consolaNormal = new ConsolaNormal();

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //GETTERS
    public ArrayList<ArrayList<Casilla>> getLados() {
        return lados;
    }

    public ArrayList<Avatar> getAvatares() {
        return avatares;
    }

    public Usuario getBanco() {
        return banco;
    }

    public ArrayList<Grupo> getGrupos() {
        return grupos;
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //SETTERS
    public void setLados(ArrayList<ArrayList<Casilla>> lados) {
        if (lados.size() == 4) {
            this.lados = lados;
        } else {
            consolaNormal.imprimir("ERROR");
        }
    }

    public void setBanco(Usuario banco) {
        this.banco = banco;
    }

    public void setAvatares(ArrayList<Avatar> avatares) {
        if ((2 <= avatares.size()) && (avatares.size() <= 6)) {
            this.avatares = avatares;
        } else {
            consolaNormal.imprimir("ERROR: DEMASIADOS AVATARES");
        }
    }

    public void setGrupos(ArrayList<Grupo> grupos) {
        if ((!grupos.isEmpty()) && (grupos.size() <= 10)) {
            this.grupos = grupos;
        } else {
            consolaNormal.imprimir("Error");
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //CONSTRUCTORAS
    public Tablero(ArrayList<Avatar> avatares, Usuario banco, int precio) {
        this.banco = banco;
        Especial casilla0 = new Especial("Inicial", 0, "Inicial");
        casilla0.añadirVeces(avatares.size(), 1);
        ArrayList<Grupo> grupos = new ArrayList<>();

        ArrayList<Propiedad> Negro = new ArrayList<>();
        ArrayList<Propiedad> Cian = new ArrayList<>();
        ArrayList<Propiedad> Rosa = new ArrayList<>();
        ArrayList<Propiedad> Naranja = new ArrayList<>();
        ArrayList<Propiedad> Rojo = new ArrayList<>();
        ArrayList<Propiedad> Marron = new ArrayList<>();
        ArrayList<Propiedad> Verde = new ArrayList<>();
        ArrayList<Propiedad> Azul = new ArrayList<>();
        ArrayList<Propiedad> g9 = new ArrayList<>();
        ArrayList<Propiedad> g10= new ArrayList<>();



        this.avatares = avatares;
        for (int i = 0; i < this.avatares.size(); i++) {
            this.avatares.get(i).setPosicion(casilla0);
            casilla0.getAvatares().add(this.avatares.get(i));
        }


        Casilla casilla1 = new Solar("Solar1",1,precio, this.banco,"Negro");
        casilla1.añadirVeces(avatares.size(), 0);
        Negro.add((Propiedad) casilla1);
        Casilla casilla3 = new Solar("Solar2",3,precio, this.banco,"Negro");
        Propiedad c3 = (Propiedad) casilla3;
        Negro.add(c3);
        casilla3.añadirVeces(avatares.size(), 0);

        Grupo negro = new Grupo("Negro", this.banco, precio, Negro);
        grupos.add(negro);
        ((Propiedad) casilla1).setGrupo(negro);
        ((Propiedad) casilla3).setGrupo(negro);


        Casilla casilla6 = new Solar("Solar3",6,precio, this.banco,"Cian");
        casilla6.añadirVeces(avatares.size(), 0);
        Propiedad c6 = (Propiedad) casilla6;
        Cian.add(c6);
        Casilla casilla8 = new Solar("Solar4",8,precio, this.banco,"Cian");
        Propiedad c8 = (Propiedad) casilla8;
        Cian.add(c8);
        casilla8.añadirVeces(avatares.size(), 0);
        Casilla casilla9 = new Solar("Solar5",9,precio, this.banco,"Cian");
        casilla9.añadirVeces(avatares.size(), 0);
        Propiedad c9 = (Propiedad) casilla9;
        Cian.add(c9);

        Grupo cian = new Grupo("Cian", this.banco, precio, Cian);
        grupos.add(cian);
        ((Propiedad) casilla6).setGrupo(cian);
        ((Propiedad) casilla8).setGrupo(cian);
        ((Propiedad) casilla9).setGrupo(cian);


        Casilla casilla11 = new Solar("Solar6",11,precio, this.banco,"Rosa");
        casilla11.añadirVeces(avatares.size(), 0);
        Propiedad c11 = (Propiedad) casilla11;
        Rosa.add(c11);
        Casilla casilla13 = new Solar("Solar7",13,precio, this.banco,"Rosa");
        Propiedad c13 = (Propiedad) casilla13;
        Rosa.add(c13);
        casilla13.añadirVeces(avatares.size(), 0);
        Casilla casilla14 = new Solar("Solar8",14,precio, this.banco,"Rosa");
        casilla14.añadirVeces(avatares.size(), 0);
        Propiedad c14 = (Propiedad) casilla14;
        Rosa.add(c14);

        Grupo rosa = new Grupo("Rosa", this.banco, precio, Rosa);
        grupos.add(rosa);
        ((Propiedad) casilla11).setGrupo(rosa);
        ((Propiedad) casilla13).setGrupo(rosa);
        ((Propiedad) casilla14).setGrupo(rosa);



        Casilla casilla16 = new Solar("Solar9",16,precio, this.banco,"Naranja");
        casilla16.añadirVeces(avatares.size(), 0);
        Propiedad c16 = (Propiedad) casilla16;
        Naranja.add(c16);
        Casilla casilla18 = new Solar("Solar10",18,precio, this.banco,"Naranja");
        Propiedad c18 = (Propiedad) casilla18;
        Naranja.add(c18);
        casilla18.añadirVeces(avatares.size(), 0);
        Casilla casilla19 = new Solar("Solar11",19,precio, this.banco,"Naranja");
        casilla19.añadirVeces(avatares.size(), 0);
        Propiedad c19 = (Propiedad) casilla19;
        Naranja.add(c19);
        Grupo naranja = new Grupo("Naranja", this.banco, precio, Naranja);
        grupos.add(naranja);
        ((Propiedad) casilla16).setGrupo(naranja);
        ((Propiedad) casilla18).setGrupo(naranja);
        ((Propiedad) casilla19).setGrupo(naranja);

        Casilla casilla21 = new Solar("Solar12",1,precio, this.banco,"Rojo");
        casilla21.añadirVeces(avatares.size(), 0);
        Propiedad c21 = (Propiedad) casilla21;
        Rojo.add(c21);
        Casilla casilla23 = new Solar("Solar13",3,precio, this.banco,"Rojo");
        Propiedad c23 = (Propiedad) casilla23;
        Rojo.add(c23);
        casilla23.añadirVeces(avatares.size(), 0);
        Casilla casilla24 = new Solar("Solar14",24,precio, this.banco,"Rojo");
        casilla24.añadirVeces(avatares.size(), 0);
        Propiedad c24 = (Propiedad) casilla24;
        Rojo.add(c24);
        Grupo rojo = new Grupo("Rojo", this.banco, precio, Rojo);
        grupos.add(rojo);
        ((Propiedad) casilla21).setGrupo(rojo);
        ((Propiedad) casilla23).setGrupo(rojo);
        ((Propiedad) casilla24).setGrupo(rojo);


        Casilla casilla26 = new Solar("Solar15",26,precio, this.banco,"Marron");
        casilla26.añadirVeces(avatares.size(), 0);
        Propiedad c26 = (Propiedad) casilla26;
        Marron.add(c26);
        Casilla casilla27= new Solar("Solar16",27,precio, this.banco,"Marron");
        Propiedad c27 = (Propiedad) casilla27;
        Marron.add(c27);
        casilla27.añadirVeces(avatares.size(), 0);
        Casilla casilla29 = new Solar("Solar17",29,precio, this.banco,"Marron");
        casilla29.añadirVeces(avatares.size(), 0);
        Propiedad c29 = (Propiedad) casilla29;
        Marron.add(c29);
        Grupo marron = new Grupo("Marron", this.banco, precio, Marron);
        grupos.add(marron);
        ((Propiedad) casilla26).setGrupo(marron);
        ((Propiedad) casilla27).setGrupo(marron);
        ((Propiedad) casilla29).setGrupo(marron);



        Casilla casilla31 = new Solar("Solar18",31,precio, this.banco,"Verde");
        casilla31.añadirVeces(avatares.size(), 0);
        Propiedad c31 = (Propiedad) casilla31;
        Verde.add(c31);
        Casilla casilla32 = new Solar("Solar19",32,precio, this.banco,"Verde");
        Propiedad c32 = (Propiedad) casilla32;
        Verde.add(c32);
        casilla32.añadirVeces(avatares.size(), 0);
        Casilla casilla34 = new Solar("Solar20",34,precio, this.banco,"Verde");
        casilla34.añadirVeces(avatares.size(), 0);
        Propiedad c34 = (Propiedad) casilla34;
        Verde.add(c34);

        Grupo verde = new Grupo("Verde", this.banco, precio, Verde);
        grupos.add(verde);
        ((Propiedad) casilla31).setGrupo(verde);
        ((Propiedad) casilla32).setGrupo(verde);
        ((Propiedad) casilla34).setGrupo(verde);


        Casilla casilla37 = new Solar("Solar21", 37, precio, this.banco, "Azul");
        casilla37.añadirVeces(avatares.size(), 0);
        Azul.add((Propiedad) casilla37);
        Casilla casilla39 = new Solar("Solar22", 39, precio, this.banco, "Azul");
        casilla39.añadirVeces(avatares.size(), 0);
        Azul.add((Propiedad) casilla39);
        Grupo azul = new Grupo("Azul", this.banco, precio, Azul);
        grupos.add(azul);
        ((Propiedad) casilla37).setGrupo(azul);
        ((Propiedad) casilla39).setGrupo(azul);

        float v = 0;
        for (int i = 0; i < banco.getPropiedades().size(); i++) {
            v += banco.getPropiedades().get(i).getValor();
        }
        banco.setVuelta(v / banco.getPropiedades().size());


        Casilla casilla5 = new Transporte("Trans1", 5, banco.getVuelta(),banco.getVuelta(), this.banco);
        casilla5.añadirVeces(avatares.size(), 0);
        g9.add((Propiedad) casilla5);
        Casilla casilla15 = new Transporte("Trans2", 15, banco.getVuelta(),banco.getVuelta(), this.banco);
        casilla15.añadirVeces(avatares.size(), 0);
        g9.add((Propiedad) casilla15);
        Casilla casilla25 = new Transporte("Trans3", 25, banco.getVuelta(),banco.getVuelta(), this.banco);
        casilla25.añadirVeces(avatares.size(), 0);
        g9.add((Propiedad) casilla25);
        Casilla casilla35 = new Transporte("Trans4", 35, banco.getVuelta(),banco.getVuelta(), this.banco);
        casilla35.añadirVeces(avatares.size(), 0);
        g9.add((Propiedad) casilla35);
        Grupo transportes = new Grupo("",this.banco, (int) banco.getVuelta(), g9);
        grupos.add(transportes);
        ((Propiedad) casilla5).setGrupo(transportes);
        ((Propiedad) casilla15).setGrupo(transportes);
        ((Propiedad) casilla25).setGrupo(transportes);
        ((Propiedad) casilla35).setGrupo(transportes);

        Casilla casilla12 = new Servicio("Serv1",12,banco.getVuelta() / 200, banco.getVuelta(),this.banco);
        casilla12.añadirVeces(avatares.size(), 0);
        g10.add((Propiedad) casilla12);
        Casilla casilla28 = new Servicio("Serv2",28,banco.getVuelta() / 200, banco.getVuelta(),this.banco);
        casilla28.añadirVeces(avatares.size(), 0);
        g10.add((Propiedad) casilla28);
        Grupo servicios = new Grupo("",this.banco, (int) banco.getVuelta(), g10);

        grupos.add(servicios);
        ((Propiedad) casilla12).setGrupo(servicios);
        ((Propiedad) casilla28).setGrupo(servicios);


        //Devuelve error 'Reasigned Local Variable'
        ArrayList<CartaSuerte> cartasSuerte = new ArrayList<>();
        ArrayList<CartaComunidad> cartasComunidad = new ArrayList<>();

        CartaSuerte scarta1 = new CartaSuerte(1);
        cartasSuerte.add(scarta1);
        CartaSuerte scarta2 = new CartaSuerte(2);
        cartasSuerte.add(scarta2);
        CartaSuerte scarta3 = new CartaSuerte(3);
        cartasSuerte.add(scarta3);
        CartaSuerte scarta4 = new CartaSuerte(4);
        cartasSuerte.add(scarta4);
        CartaSuerte scarta5 = new CartaSuerte(5);
        cartasSuerte.add(scarta5);
        CartaSuerte scarta6 = new CartaSuerte(6);
        cartasSuerte.add(scarta6);

        CartaComunidad ccarta1 = new CartaComunidad(1);
        cartasComunidad.add(ccarta1);
        CartaComunidad ccarta2 = new CartaComunidad(2);
        cartasComunidad.add(ccarta2);
        CartaComunidad ccarta3 = new CartaComunidad(3);
        cartasComunidad.add(ccarta3);
        CartaComunidad ccarta4 = new CartaComunidad(4);
        cartasComunidad.add(ccarta4);
        CartaComunidad ccarta5 = new CartaComunidad(5);
        cartasComunidad.add(ccarta5);
        CartaComunidad ccarta6 = new CartaComunidad(6);
        cartasComunidad.add(ccarta6);

        Casilla casilla2 = new AccionCajaComunidad("Caja1", 2, cartasComunidad);
        casilla2.añadirVeces(avatares.size(), 0);
        Casilla casilla4 = new Impuesto("Imp1", 4, banco.getVuelta());
        casilla4.añadirVeces(avatares.size(), 0);
        Casilla casilla7 = new AccionSuerte("Suerte1",7, cartasSuerte);
        casilla7.añadirVeces(avatares.size(), 0);

        Casilla casilla10 = new Especial("Carcel", 10,  "Carcel"); //(int) (banco.getVuelta() * 0.25),
        casilla10.añadirVeces(avatares.size(), 0);
        Casilla casilla17 = new AccionCajaComunidad("Caja2",17, cartasComunidad);
        casilla17.añadirVeces(avatares.size(), 0);
        Casilla casilla20 = new Parking("Parking", 20);
        casilla20.añadirVeces(avatares.size(), 0);
        Casilla casilla22 = new AccionSuerte("Suerte2", 22, cartasSuerte);
        casilla22.añadirVeces(avatares.size(), 0);

        Casilla casilla30 = new Especial("IrCarcel", 30,"IrCarcel");
        casilla30.añadirVeces(avatares.size(), 0);
        Casilla casilla33 = new AccionCajaComunidad("Caja3", 33, cartasComunidad);
        casilla33.añadirVeces(avatares.size(), 0);
        Casilla casilla36 = new AccionSuerte("Suerte3", 36, cartasSuerte);
        casilla36.añadirVeces(avatares.size(), 0);
        Casilla casilla38 = new Impuesto("Imp2", 38, (banco.getVuelta() / 2));
        casilla38.añadirVeces(avatares.size(), 0);

        ArrayList<Casilla> sur = new ArrayList<>();
        sur.add(casilla0);
        sur.add(casilla1);
        sur.add(casilla2);
        sur.add(casilla3);
        sur.add(casilla4);
        sur.add(casilla5);
        sur.add(casilla6);
        sur.add(casilla7);
        sur.add(casilla8);
        sur.add(casilla9);

        ArrayList<Casilla> oeste = new ArrayList<>();
        oeste.add(casilla10);
        oeste.add(casilla11);
        oeste.add(casilla12);
        oeste.add(casilla13);
        oeste.add(casilla14);
        oeste.add(casilla15);
        oeste.add(casilla16);
        oeste.add(casilla17);
        oeste.add(casilla18);
        oeste.add(casilla19);


        ArrayList<Casilla> norte = new ArrayList<>();
        norte.add(casilla20);
        norte.add(casilla21);
        norte.add(casilla22);
        norte.add(casilla23);
        norte.add(casilla24);
        norte.add(casilla25);
        norte.add(casilla26);
        norte.add(casilla27);
        norte.add(casilla28);
        norte.add(casilla29);
        ArrayList<Casilla> este = new ArrayList<>();
        este.add(casilla30);
        este.add(casilla31);
        este.add(casilla32);
        este.add(casilla33);
        este.add(casilla34);
        este.add(casilla35);
        este.add(casilla36);
        este.add(casilla37);
        este.add(casilla38);
        este.add(casilla39);


        ArrayList<ArrayList<Casilla>> Tablero = new ArrayList<>();
        Tablero.add(sur);
        Tablero.add(oeste);
        Tablero.add(norte);
        Tablero.add(este);

        this.lados = Tablero;
        this.grupos = grupos;

    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //MÉTODOS FUNCIONALES
    public void pasarinicio(Avatar avatar) {
        if (avatar.getPosicion().equals(lados.get(0).get(0))) {
            avatar.getJugador().transeferirDinero(avatar.getJugador(), banco, banco.getVuelta());
        }
    }

    public void moverse(Avatar avatar, int movimientos) {
        int posicion, fin = 0;
        //Comprobar:
        //Pelota: movimientos totales, inicio, fin
        //Coche: movimientos totales, inicio, fin, compras

        posicion = avatar.getPosicion().getPosicion();
        fin = posicion + movimientos;
        if (fin > 40) {
            fin = fin - 40;
        }
        if (fin < 0) {
            fin = 40 + fin;
            int res = fin / 10;
            int lado = (int) Math.floor(res);
            Juego.consolaNormal.imprimir("El avatar " + avatar.getSymbol() + " retrocede " + (-1) * movimientos + " posiciones, desde " + avatar.getPosicion().getNombre() + " hasta " + this.lados.get(lado).get(fin % 10).getNombre());
            moverse(avatar, avatar.getPosicion(), this.lados.get(lado).get(fin % 10));

        } else {
            int res = fin / 10;
            int lado = (int) Math.floor(res);
            Juego.consolaNormal.imprimir("El avatar " + avatar.getSymbol() + " avanza " + movimientos + " posiciones, desde " + avatar.getPosicion().getNombre() + " hasta " + this.lados.get(lado).get(fin % 10).getNombre());
            moverse(avatar, avatar.getPosicion(), this.lados.get(lado).get(fin % 10));
        }

    }

    public void moverse(Avatar av, Casilla inicio, Casilla fin) {
        try{
            if (lados.get(3).contains(inicio) && lados.get(0).contains(fin) && (!fin.equals(lados.get(1).get(0)))) {
                av.getJugador().setFortuna(av.getJugador().getFortuna() + this.banco.getVuelta());
                av.getJugador().setGanadoCasillaSalida(av.getJugador().getGanadoCasillaSalida() + this.banco.getVuelta());
                av.setVueltas(av.getVueltas() + 1);
                av.setVueltastotales(av.getVueltastotales() + 1);
                Juego.consolaNormal.imprimir("El avatar " + av.getSymbol() + " pasa por la casilla de inicio y su fortuna incrementa en " + this.banco.getVuelta() + "\n");
            } else if (lados.get(3).contains(inicio) && lados.get(1).contains(fin) && (!fin.equals(lados.get(1).get(0)))) {
                av.getJugador().setFortuna(av.getJugador().getFortuna() + this.banco.getVuelta());
                av.getJugador().setGanadoCasillaSalida(av.getJugador().getGanadoCasillaSalida() + this.banco.getVuelta());
                av.setVueltas(av.getVueltas() + 1);
                av.setVueltastotales(av.getVueltastotales() + 1);
                Juego.consolaNormal.imprimir("El avatar " + av.getSymbol() + " pasa por la casilla de inicio y su fortuna incrementa en " + this.banco.getVuelta() + "\n");
            } else if (lados.get(2).contains(inicio) && lados.get(0).contains(fin) && (!fin.equals(lados.get(1).get(0)))) {
                av.getJugador().setFortuna(av.getJugador().getFortuna() + this.banco.getVuelta());
                av.getJugador().setGanadoCasillaSalida(av.getJugador().getGanadoCasillaSalida() + this.banco.getVuelta());
                av.setVueltas(av.getVueltas() + 1);
                av.setVueltastotales(av.getVueltastotales() + 1);
                Juego.consolaNormal.imprimir("El avatar " + av.getSymbol() + " pasa por la casilla de inicio y su fortuna incrementa en " + this.banco.getVuelta() + "\n");
            }else if (lados.get(0).contains(inicio) && lados.get(3).contains(fin)){
                av.getJugador().setFortuna(av.getJugador().getFortuna() - this.banco.getVuelta());
                av.getJugador().setGanadoCasillaSalida(av.getJugador().getGanadoCasillaSalida() - this.banco.getVuelta());
                av.setVueltas(av.getVueltas() - 1);
                av.setVueltastotales(av.getVueltastotales() - 1);
                Juego.consolaNormal.imprimir("El avatar " + av.getSymbol() + " retrocede pasando por la casilla de inicio y su devuelve el valor de una vuelta, " + this.banco.getVuelta() + "\n");
            }else if (lados.get(0).contains(inicio) && lados.get(2).contains(fin)){
                av.getJugador().setFortuna(av.getJugador().getFortuna() - this.banco.getVuelta());
                av.getJugador().setGanadoCasillaSalida(av.getJugador().getGanadoCasillaSalida() - this.banco.getVuelta());
                av.setVueltas(av.getVueltas() - 1);
                av.setVueltastotales(av.getVueltastotales() - 1);
                Juego.consolaNormal.imprimir("El avatar " + av.getSymbol() + " retrocede pasando por la casilla de inicio y su devuelve el valor de una vuelta, " + this.banco.getVuelta() + "\n");
            }else if (lados.get(1).contains(inicio) && lados.get(3).contains(fin)){
                av.getJugador().setFortuna(av.getJugador().getFortuna() - this.banco.getVuelta());
                av.getJugador().setGanadoCasillaSalida(av.getJugador().getGanadoCasillaSalida() - this.banco.getVuelta());
                av.setVueltas(av.getVueltas() - 1);
                av.setVueltastotales(av.getVueltastotales() - 1);
                Juego.consolaNormal.imprimir("El avatar " + av.getSymbol() + " retrocede pasando por la casilla de inicio y su devuelve el valor de una vuelta, " + this.banco.getVuelta() + "\n");
            }

            av.setPosicion(fin);
            inicio.getAvatares().remove(av);
            fin.getAvatares().add(av);
            int veces = fin.getVeces().get(av.getJugador().getNumero()) + 1;
            fin.getVeces().remove(av.getJugador().getNumero());
            fin.getVeces().add(av.getJugador().getNumero(), veces);
        }catch (Dinero d){
            Juego.consolaNormal.imprimir(d.getMessage());
        }


        //System.out.println(fin.getVeces().get(av.getJugador().getNumero()));
    }

    public void mandarcarcel(Usuario usuario) {
        usuario.getAv().getPosicion().getAvatares().remove(usuario.getAv());
        usuario.getAv().setPosicion(lados.get(1).get(0));
        usuario.getAv().entrarCarcel();
        lados.get(1).get(0).getAvatares().add(usuario.getAv());
        usuario.setVecesEnCarcel();
    }

    public ArrayList<Propiedad> propiedades() {
        ArrayList<Propiedad> propiedades = new ArrayList<>();
        propiedades.add((Propiedad) lados.get(0).get(1));
        propiedades.add((Propiedad) lados.get(0).get(3));
        propiedades.add((Propiedad) lados.get(0).get(5));
        propiedades.add((Propiedad) lados.get(0).get(6));
        propiedades.add((Propiedad) lados.get(0).get(8));
        propiedades.add((Propiedad) lados.get(0).get(9));

        propiedades.add((Propiedad) lados.get(1).get(1));
        propiedades.add((Propiedad) lados.get(1).get(2));
        propiedades.add((Propiedad) lados.get(1).get(3));
        propiedades.add((Propiedad) lados.get(1).get(4));
        propiedades.add((Propiedad) lados.get(1).get(5));
        propiedades.add((Propiedad) lados.get(1).get(6));
        propiedades.add((Propiedad) lados.get(1).get(8));
        propiedades.add((Propiedad) lados.get(1).get(9));

        propiedades.add((Propiedad) lados.get(2).get(1));
        propiedades.add((Propiedad) lados.get(2).get(3));
        propiedades.add((Propiedad) lados.get(2).get(4));
        propiedades.add((Propiedad) lados.get(2).get(5));
        propiedades.add((Propiedad) lados.get(2).get(6));
        propiedades.add((Propiedad) lados.get(2).get(9));

        propiedades.add((Propiedad) lados.get(3).get(1));
        propiedades.add((Propiedad) lados.get(3).get(2));
        propiedades.add((Propiedad) lados.get(3).get(4));
        propiedades.add((Propiedad) lados.get(3).get(5));
        propiedades.add((Propiedad) lados.get(3).get(7));
        propiedades.add((Propiedad) lados.get(3).get(9));

        return propiedades;

    }

    public void listarEdificios() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < this.grupos.get(i).getPropiedades().size(); j++) {
                Solar s = (Solar) this.grupos.get(i).getPropiedades().get(j);
                if (!s.getCasas().isEmpty() || !s.getHoteles().isEmpty() || !s.getPiscinas().isEmpty() || !s.getPistaDeportes().isEmpty()) {
                    Juego.consolaNormal.imprimir("Propiedad:" + s.getNombre() + "\n");
                    Juego.consolaNormal.imprimir("Casas:" + s.getCasas() + "\n");
                    Juego.consolaNormal.imprimir("Hoteles:" + s.getHoteles() + "\n");
                    Juego.consolaNormal.imprimir("Piscinas:" + s.getPiscinas() + "\n");
                    Juego.consolaNormal.imprimir("Pistas de deporte:" + s.getPistaDeportes() + "\n");
                    Juego.consolaNormal.imprimir("Alquiler:" + s.getAlquiler() + "\n");
                }
            }
        }
    }

    public void listarEdificiosGrupo(String color) {
        int condicion1 = 0;
        int condicion2 = 0;
        String r = "";

        for (int i = 0; i < 8; i++) {
            if (this.grupos.get(i).getColor().equals(color)) {
                for (int j = 0; j < this.grupos.get(i).getPropiedades().size(); j++){
                    Solar s = (Solar) this.grupos.get(i).getPropiedades().get(j);
                    condicion2 = 1;
                    r +="\n Edificios: \n";
                    r += "Casas:";
                    if(!s.getCasas().isEmpty()){
                        r += "[";
                        for (int k = 0; k < s.getCasas().size(); k++){
                            r += "%s," +s.getCasas().get(k).toString();
                        }
                        r += "]\n";
                    }else{
                        r += "Ninguna\n";
                    }
                    r += "Hoteles:";
                    if(!(s.getHoteles().isEmpty())){
                        r += "[";
                        for (int k = 0; k < s.getHoteles().size(); k++){
                            r += "%s," +s.getHoteles().get(k).toString();
                        }
                        r += "]\n";
                    }else{
                        r += "Ninguna\n";
                    }
                    r += "Piscinas:";
                    if(!(s.getPiscinas().isEmpty())){
                        r += "[";
                        for (int k = 0; k < s.getPiscinas().size(); k++){
                            r += "%s," +s.getPiscinas().get(k).toString();
                        }
                        r += "]\n";
                    }else{
                        r += "Ninguna\n";
                    }
                    r += "Pistas:";
                    if(!(s.getPistaDeportes().isEmpty())){
                        r += "[";
                        for (int k = 0; k < s.getPistaDeportes().size(); k++){
                            r += "%s," +s.getPistaDeportes().get(k).toString();
                        }
                        r += "]\n";
                    }else{
                        r += "Ninguna\n";
                    }
                }

                /*for (int j = 0; j < this.grupos.get(i).getPropiedades().size() ; j++) {
                    if (this.grupos.get(i).getPropiedades().get(j).getCasas() != 0 || this.grupos.get(i).getPropiedades().get(j).getnHoteles() != 0 || this.grupos.get(i).getPropiedades().get(j).getnPiscinas() != 0 || this.grupos.get(i).getPropiedades().get(j).getnPistasDeporte() != 0) {
                        consolaNormal.imprimir("Propiedad:" + this.grupos.get(i).getPropiedades().get(j).getNombre() + "\n");
                        consolaNormal.imprimir("Hoteles:" + this.grupos.get(i).getPropiedades().get(j).getHoteles() + "\n");
                        consolaNormal.imprimir("Casas:" + this.grupos.get(i).getPropiedades().get(j).getCasas() + "\n");
                        consolaNormal.imprimir("Piscinas:" + this.grupos.get(i).getPropiedades().get(j).getPiscinas() + "\n");
                        consolaNormal.imprimir("Pistas de deporte:" + this.grupos.get(i).getPropiedades().get(j).getPistas() + ",\n");
                        consolaNormal.imprimir("Alquiler:" + this.grupos.get(i).getPropiedades().get(j).getAlquiler() + "\n");
                        condicion1 = 1;
                    }
                }*/
            }
        }
        if(condicion2 == 0){
            Juego.consolaNormal.imprimir("No existe un grupo dentro del tablero con ese nombre\n");
        }else{
            if(condicion1 == 0){
                Juego.consolaNormal.imprimir("No existen edificios en el grupo\n");
            }
        }
    }

    public void estadisticas_generales() {
        String masrentable = new String("Ninguna");
        float c_rentabilidad = 0;
        float grupo = 0;
        int posicion = 0;
        ArrayList<Float> grentabilidad = new ArrayList<>();
        String gmasrentable = new String("Ninguno");

        String masvueltas = new String();
        int vueltas = 0;
        String masdados = new String();
        int dados = 0;
        String enCabeza = new String();
        float valor = 0;

        String masfrecuentada = new String("Ninguna");
        int frecuencia = 0;
        int Mfrecuentada = 0;


        for (int i = 0; i < this.grupos.size(); i++) {
            for (int j = 0; j < this.grupos.get(i).getPropiedades().size(); j++) {
                if (this.grupos.get(i).getPropiedades().get(j).getRentabilidad() > c_rentabilidad) {
                    c_rentabilidad = this.grupos.get(i).getPropiedades().get(j).getRentabilidad();
                    masrentable = this.grupos.get(i).getPropiedades().get(j).getNombre();
                }
                grupo += this.grupos.get(i).getPropiedades().get(j).getRentabilidad();
            }
            grentabilidad.add(grupo);
            grupo = 0;
        }

        for (int i = 0; i < grentabilidad.size(); i++){
            if(grentabilidad.get(i) > grupo){
                grupo = grentabilidad.get(i);
                posicion = i;
            }
        }

        gmasrentable = this.grupos.get(posicion).getColor();


        for (int i = 0; i < this.lados.size(); i++) {
            for (int j = 0; j < this.lados.get(i).size(); j++) {
                frecuencia = 0;
                for (int k = 0; k < this.lados.get(i).get(j).getVeces().size(); k++) {
                    frecuencia += this.lados.get(i).get(j).getVeces().get(k);
                }
                if (frecuencia > Mfrecuentada) {
                    masfrecuentada = this.lados.get(i).get(j).getNombre();
                    Mfrecuentada=frecuencia;
                }
            }
        }


        for (int i = 0; i < avatares.size(); i++) {
            if (this.avatares.get(i).getVueltastotales() > vueltas) {
                masvueltas = this.avatares.get(i).getJugador().getNombre();
                vueltas = this.avatares.get(i).getVueltastotales();
            }

            if (this.avatares.get(i).getJugador().getnTiradas() > dados) {
                masdados = this.avatares.get(i).getJugador().getNombre();
                dados = this.avatares.get(i).getJugador().getnTiradas();
            }
            float fortuna = this.avatares.get(i).getJugador().getFortuna();

            for (int j = 0; j < this.avatares.get(i).getJugador().getPropiedades().size(); j++) {
                fortuna += this.avatares.get(i).getJugador().getPropiedades().get(j).getValor();
            }

            for (int j = 0; j < this.avatares.get(i).getJugador().getCasas().size(); j++) {
                fortuna += this.avatares.get(i).getJugador().getCasas().get(j).getValor();
            }
            for (int j = 0; j < this.avatares.get(i).getJugador().getHoteles().size(); j++) {
                fortuna += this.avatares.get(i).getJugador().getHoteles().get(j).getValor();
            }
            for (int j = 0; j < this.avatares.get(i).getJugador().getPiscinas().size(); j++) {
                fortuna += this.avatares.get(i).getJugador().getPiscinas().get(j).getValor();
            }
            for (int j = 0; j < this.avatares.get(i).getJugador().getPistas().size(); j++) {
                fortuna += this.avatares.get(i).getJugador().getPistas().get(j).getValor();
            }

            if (fortuna > valor) {
                enCabeza = this.avatares.get(i).getJugador().getNombre();
                valor = fortuna;
            }
        }
        Juego.consolaNormal.imprimir("casillaMasRentable: "+masrentable);
        Juego.consolaNormal.imprimir("grupoMasRentable: "+gmasrentable);
        Juego.consolaNormal.imprimir("casillaMasFrecuentada: "+masfrecuentada);
        Juego.consolaNormal.imprimir("jugadorMasVueltas: "+masvueltas);
        Juego.consolaNormal.imprimir("jugadorMasVecesDados: "+masdados);
        Juego.consolaNormal.imprimir("jugadorEnCabeza: "+enCabeza);

    }

    //MÉTODO 'toString()'
    @Override
    public String toString() {
        String toString = """
                %s
                |%s|%s|%s|%s|%s|%s|%s|%s|%s|%s|%s|
                %s
                |%s|          %s              |%s|
                %s%s%s
                |%s|          %s              |%s|
                %s%s%s
                |%s|          %s              |%s|
                %s%s%s
                |%s|          %s              |%s|
                %s%s%s
                |%s|          %s              |%s|
                %s%s%s
                |%s|          %s              |%s|
                %s%s%s
                |%s|          %s              |%s|
                %s%s%s               
                |%s|          %s              |%s|
                %s%s%s
                |%s|          %s              |%s|
                %s
                |%s|%s|%s|%s|%s|%s|%s|%s|%s|%s|%s|
                %s
                                """.formatted("─".repeat(167),

                lados.get(2).get(0).casillaavatar(), ("\033[0;31m" +lados.get(2).get(1).casillaavatar()), ("\033[0;38m" +lados.get(2).get(2).casillaavatar()), ("\033[0;31m" + lados.get(2).get(3).casillaavatar()), ("\033[0;31m" + lados.get(2).get(4).casillaavatar()), ("\033[0;38m" +lados.get(2).get(5).casillaavatar()), ("\033[1;35m" + lados.get(2).get(6).casillaavatar()), ("\033[1;35m" + lados.get(2).get(7).casillaavatar()), ("\033[0;38m" +lados.get(2).get(8).casillaavatar()), ("\033[1;35m" + lados.get(2).get(9).casillaavatar()), ("\033[0;38m" +lados.get(3).get(0).casillaavatar()),
                ("\033[0;38m" + "─".repeat(167)),
                ("\033[0;33m" + lados.get(1).get(9).casillaavatar()), (" ".repeat(111)), ("\033[0;32m" + lados.get(3).get(1).casillaavatar()),
                ("\033[0;38m" + "─".repeat(16)),(" ".repeat(135)),("\033[0;38m" + "─".repeat(16)),
                ("\033[0;33m" + lados.get(1).get(8).casillaavatar()), (" ".repeat(111)), ("\033[0;32m" + lados.get(3).get(2).casillaavatar()),
                ("\033[0;38m" + "─".repeat(16)),(" ".repeat(135)),("\033[0;38m" + "─".repeat(16)),
                lados.get(1).get(7).casillaavatar(), (" ".repeat(111)), lados.get(3).get(3).casillaavatar(),
                ("\033[0;38m" + "─".repeat(16)),(" ".repeat(135)),("\033[0;38m" + "─".repeat(16)),
                ("\033[0;33m" + lados.get(1).get(6).casillaavatar()), (" ".repeat(111)), ("\033[0;32m" + lados.get(3).get(4).casillaavatar()),
                ("\033[0;38m" + "─".repeat(16)),(" ".repeat(135)),("\033[0;38m" + "─".repeat(16)),
                lados.get(1).get(5).casillaavatar(), (" ".repeat(111)), lados.get(3).get(5).casillaavatar(),
                ("\033[0;38m" + "─".repeat(16)),(" ".repeat(135)),("\033[0;38m" + "─".repeat(16)),
                ("\033[0;35m" + lados.get(1).get(4).casillaavatar()), (" ".repeat(111)), ("\033[0;38m" + lados.get(3).get(6).casillaavatar()),
                ("\033[0;38m" + "─".repeat(16)),(" ".repeat(135)),("\033[0;38m" + "─".repeat(16)),
                ("\033[0;35m" + lados.get(1).get(3).casillaavatar()), (" ".repeat(111)), ("\033[0;34m" + lados.get(3).get(7).casillaavatar()),
                ("\033[0;38m" + "─".repeat(16)),(" ".repeat(135)),("\033[0;38m" + "─".repeat(16)),
                lados.get(1).get(2).casillaavatar(), (" ".repeat(111)), lados.get(3).get(8).casillaavatar(),
                ("\033[0;38m" + "─".repeat(16)),(" ".repeat(135)),("\033[0;38m" + "─".repeat(16)),
                ("\033[0;35m" + lados.get(1).get(1).casillaavatar()), (" ".repeat(111)), ("\033[0;34m" + lados.get(3).get(9).casillaavatar()),
                ("\033[0;38m" + "─".repeat(167)),
                lados.get(1).get(0).casillaavatar(), ("\033[0;36m" + lados.get(0).get(9).casillaavatar()), ("\033[0;36m" + lados.get(0).get(8).casillaavatar()), ("\033[0;38m" +lados.get(0).get(7).casillaavatar()), ("\033[0;36m" + lados.get(0).get(6).casillaavatar()), ("\033[0;38m" +lados.get(0).get(5).casillaavatar()), ("\033[0;38m" + lados.get(0).get(4).casillaavatar()), ("\033[0;38m" + lados.get(0).get(3).casillaavatar()), ("\033[0;38m" + lados.get(0).get(2).casillaavatar()), ("\033[0;38m" + lados.get(0).get(1).casillaavatar()), ("\033[0;38m" + lados.get(0).get(0).casillaavatar()),
                ("\033[0;38m" + "─".repeat(167))

        );

        return toString;
    }

}
