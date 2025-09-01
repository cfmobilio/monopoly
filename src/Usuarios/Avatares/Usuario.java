package Usuarios.Avatares;

import Excepciones.AI.Accion_Imposible;
import Excepciones.AI.Bancarrota;
import Excepciones.AI.Propiedad.Hipotecado;
import Excepciones.AI.Propiedad.NoPerteneciente;
import Excepciones.FR.Dinero;
import Excepciones.FR.Limite;
import Excepciones.FR.Nombre;
import Interfaces.ConsolaNormal;
import Tableros.*;
import Tableros.Edificios.*;
import Tableros.Propiedades.*;
import Tratos.Trato;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Set;

public class Usuario {
    //ATRIBUTOS
    private String nombre;
    private Avatar av;
    private Boolean esSolvente;
    private float gasto;
    private Boolean bancarrota;
    private float fortuna;
    private int nTiradas;
    private int vecesTiradas;
    private int vecesPosibles;
    private int dadosdobles;
    private ArrayList<Propiedad> propiedades;
    private ArrayList<Propiedad> hipotecado;
    private ArrayList<Casa> casas;
    private ArrayList<Hotel> hoteles;
    private ArrayList<Piscina> piscinas;
    private ArrayList<PistaDeporte> pistas;
    private float dinertoInvertido;
    private float pagoTasasImpuestos;
    private float pagoAlquileres;
    private float cobreAlquileres;
    private float ganadoCasillaSalida;
    private float ganadoParking;
    private int vecesEnCarcel;
    private float vuelta;
    private int numero;
    private ArrayList<Trato> tratos;
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //GETTERS
    public String getNombre() {
        return nombre;
    }
    public Avatar getAv() {
        return av;
    }
    public Boolean getEsSolvente() {
        return esSolvente;
    }
    public float getGasto() {
        return gasto;
    }
    public Boolean getBancarrota() {
        return bancarrota;
    }
    public float getFortuna() {
        return fortuna;
    }
    public int getnTiradas() {
        return nTiradas;
    }
    public int getVecesTiradas() {
        return vecesTiradas;
    }
    public int getVecesPosibles() {
        return vecesPosibles;
    }
    public int getDadosdobles() {
        return dadosdobles;
    }
    public ArrayList<Propiedad> getPropiedades() {
        return propiedades;
    }
    public ArrayList<Propiedad> getHipotecado() {
        return hipotecado;
    }
    public ArrayList<Casa> getCasas() {
        return casas;
    }
    public ArrayList<Hotel> getHoteles() {
        return hoteles;
    }
    public ArrayList<Piscina> getPiscinas() {
        return piscinas;
    }
    public ArrayList<PistaDeporte> getPistas() {
        return pistas;
    }
    public float getVuelta() {
        return vuelta;
    }
    public float getDinertoInvertido(){return dinertoInvertido;}
    public float getPagoTasasImpuestos(){return pagoTasasImpuestos;}
    public float getPagoAlquileres(){return pagoAlquileres;}
    public float getCobreAlquileres(){return cobreAlquileres;}
    public float getGanadoCasillaSalida(){return ganadoCasillaSalida;}
    public float getGanadoParking(){return ganadoParking;}
    public int getVecesEnCarcel(){return vecesEnCarcel;}
    public int getNumero() {
        return numero;
    }
    public ArrayList<Trato> getTratos() {
        return tratos;
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //SETTERS:
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setAv(Avatar av) {
        this.av = av;
    }
    public void setEsSolvente(Boolean esSolvente) {
        this.esSolvente = esSolvente;
    }
    public void setGasto(float gasto) {
        this.gasto = gasto;
    }
    public void setBancarrota(Boolean bancarrota) {
        this.bancarrota = bancarrota;
    }
    public void setFortuna(float fortuna) throws Dinero {
        if(fortuna>=0){
            this.fortuna = fortuna;
        }else{
            throw new Dinero("Error, fortuna no puede ser menor a 0");
        }

    }
    public void setnTiradas(int nTiradas) {
        this.nTiradas = nTiradas;
    }
    public void setVecesTiradas(int vecesTiradas) {
        this.vecesTiradas = vecesTiradas;
    }
    public void setVecesPosibles(int vecesPosibles) {
        this.vecesPosibles = vecesPosibles;
    }
    public void setDadosdobles(int dadosdobles) {
        this.dadosdobles = dadosdobles;
    }
    public void setPropiedades(ArrayList<Propiedad> propiedades) {
        this.propiedades = propiedades;
    }
    public void setHipotecado(ArrayList<Propiedad> hipotecado) {
        this.hipotecado = hipotecado;
    }
    public void setVuelta(float vuelta) {
        this.vuelta = vuelta;
    }
    public void setDinertoInvertido(float dinero){
        if(dinero>=0){
            this.dinertoInvertido+=dinero;
        }else{
            Juego.consolaNormal.imprimir("Error, el valor de entrada no puede ser menor que 0");
        }
    }
    public void setPagoAlquileres(float pago) {
        if(pago>=0){
            this.pagoAlquileres+=pago;
        }else{
            Juego.consolaNormal.imprimir("Error, el valor de entrada no puede ser menor que 0");
        }
    }
    public void setCobreAlquileres(float cobro){
        if(cobro>=0){
            this.cobreAlquileres+=cobro;
        }else{
            System.out.println("Error, el valor de entrada no puede ser menor que 0");
        }
    }
    public void setPagoTasasImpuestos(float pago){
        if(pago>=0){
            this.pagoTasasImpuestos+=pago;
        }else{
            System.out.println("Error, el valor de entrada no puede ser menor que 0");
        }
    }
    public void setGanadoParking(float ganado){
        if(ganado>=0){
            this.ganadoParking+= ganado;
        }else{
            System.out.println("Error, el valor de entrada no puede ser menor que 0");
        }
    }
    public void setVecesEnCarcel(){
        this.vecesEnCarcel++;
    }
    public void setGanadoCasillaSalida(float ganado){
        if(ganado>=0){
            this.ganadoCasillaSalida+=ganado;
        }else{
            System.out.println("Error, el valor de entrada no puede ser menor que 0");
        }

    }
    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean equals (Usuario user){
        if(this.nombre.equals(user.getNombre())){
            return true;
        }else{
            return false;
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //CONSTRUCTORES:
    public Usuario(String nombre, String avatar, float fortuna, int numero) throws Nombre{
        if (fortuna>0) {
            this.nombre = nombre;
            this.numero = numero;
            this.esSolvente = true;
            switch (avatar){
                case "coche":
                    this.av = new Coche(this);
                    break;
                case "pelota":
                    this.av = new Pelota(this);
                    break;
                case "esfinge":
                    this.av = new Esfinge(this);
                    break;
                case "sombrero":
                    this.av = new Sombrero(this);
                    break;
                default:
                    throw new Nombre("El tipo de avatar indicado no es el correcto\n");
            }
            this.fortuna = fortuna;
            this.vecesTiradas = 0;
            this.vecesPosibles = 1;
            this.nTiradas = 0; //porque empiezan todos desde cero
            this.propiedades = new ArrayList<>();
            this.casas = new ArrayList<>();
            this.hoteles = new ArrayList<>();
            this.piscinas = new ArrayList<>();
            this.pistas = new ArrayList<>();
            this.hipotecado = new ArrayList<>();
            this.tratos = new ArrayList<>();
            this.vuelta = 0;
            this.gasto = 0;
            this.bancarrota= false;

        }else{
            System.out.println("Error fortuna es menor a 0");
        }
    }
    public Usuario(String nombre, Avatar av, float fortuna, int numero) {
        if(fortuna>0) {
            this.nombre = nombre;
            this.numero = numero;
            this.av = av;
            this.esSolvente = true;
            this.fortuna = fortuna;
            this.nTiradas = 0; //porque empiezan todos desde cero
            this.propiedades = new ArrayList<>();
            this.casas = new ArrayList<>();
            this.hoteles = new ArrayList<>();
            this.piscinas = new ArrayList<>();
            this.pistas = new ArrayList<>();
            this.hipotecado = new ArrayList<>();
            this.tratos = new ArrayList<>();
            this.vuelta = 0;
            this.gasto = 0;
            this.bancarrota = false;
        }else{
            System.out.println("Error fortuna no puede ser menor a 0");
        }
    }
    // Constuctor del banco
    public Usuario(float fortuna) {
        if(fortuna>0) {
            this.nombre = "Banco";
            this.av = null;
            this.esSolvente = true;
            this.fortuna = fortuna;
            this.propiedades = new ArrayList<>();
            this.nTiradas = 0; //La banca no se mueve
            this.casas = new ArrayList<>(); //La banca no edifica ni hipoteca solares.
            this.hoteles = new ArrayList<>();
            this.piscinas = new ArrayList<>();
            this.pistas = new ArrayList<>();
            this.hipotecado = new ArrayList<>();
            this.tratos = new ArrayList<>();
            this.gasto = 0;
            this.bancarrota = false;
            int v = 0;
            for (int i = 0; i < this.propiedades.size(); i++) {
                v += (int) this.propiedades.get(i).getValor();
            }
            this.vuelta = v / 2;
        }else{
            System.out.println("Error, fortuna no puede ser menor a 0");
        }
    }
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //FUNCIONALIDADES ADICIONALES:
    public String situacion_bancaria(){
        String r="";
        r+="\n Nombre:" +this.nombre;
        r+="\n Propiedades:";
        if(!propiedades.isEmpty()) {
            r += "\n[";
            for (int i = 0; i < this.propiedades.size(); i++) {
                r += " " + propiedades.get(i).getNombre();
            }
            r += "]";
        }
        r+="\n Edificios:" ;

        if(!(this.casas.isEmpty())){
            r += "[";
            for (int i = 0; i< this.casas.size(); i++){
                r += "%s," +this.casas.get(i).toString();
            }
            r += "]\n";
        }else{
            r += "Ninguna\n";
        }
        r += "Hoteles:";
        if(!(this.hoteles.isEmpty())){
            r += "[";
            for (int i = 0; i< this.hoteles.size(); i++){
                r += "%s," +this.hoteles.get(i).toString();
            }
            r += "]\n";
        }else{
            r += "Ninguna\n";
        }
        r += "Piscinas:";
        if(!(this.piscinas.isEmpty())){
            r += "[";
            for (int i = 0; i< this.piscinas.size(); i++){
                r += "%s," +this.piscinas.get(i).toString();
            }
            r += "]\n";
        }

        r+="\n Fortuna:"+this.fortuna;
        r+="\n Gastos:"+this.gasto;
        return r;
    }
    //Funcion para calcular el dinero con el que empieza la banca
    public float fortuna(Usuario banca){
        float f = 0;
        for (int i = 0; i < banca.propiedades.size() - 6; i++){
            f += (int) banca.propiedades.get(i).getValor();
        }
        f = f/3;
        return f;
    }
    //Funcion para declararse en bancarrota
    public void bancarrota(Usuario usuario1, Usuario usuario2) throws Bancarrota {
        if(!usuario1.bancarrota){
            usuario1.bancarrota = true;
            if(usuario2.getNombre().equals("Banco")){
                for (int i = 0; i < usuario1.propiedades.size(); i++){
                    if(usuario1.propiedades.get(i) instanceof Solar){
                        Solar s = (Solar) usuario1.propiedades.get(i);
                        s.getCasas().clear();
                        s.getHoteles().clear();
                        s.getPiscinas().clear();
                        s.getPistaDeportes().clear();
                    }

                    usuario2.getPropiedades().add(usuario1.propiedades.get(i));
                    usuario1.propiedades.get(i).setProtpietario(usuario2);
                    usuario1.propiedades.remove(usuario1.propiedades.get(i));
                }
                usuario1.getPropiedades().clear();
                usuario1.getCasas().clear();
                usuario1.getHoteles().clear();
                usuario1.getPiscinas().clear();
                usuario1.getPistas().clear();

                Juego.consolaNormal.imprimir("El jugador " + usuario1.getNombre() + " se ha declarado en bancarrota. Sus propiedades pasan a estar de nuevo en venta.\n");
            }else{
                try{
                    usuario2.setFortuna(usuario2.getFortuna() + usuario1.getFortuna());
                    usuario1.setFortuna(0);
                }catch (Dinero d){
                    Juego.consolaNormal.imprimir(d.getMessage());
                }

                for (int i = 0; i < usuario1.propiedades.size(); i++){
                    System.out.println(usuario1.propiedades.get(i));
                    usuario2.getPropiedades().add(usuario1.propiedades.get(i));
                    usuario1.propiedades.get(i).setProtpietario(usuario2);
                }
                usuario1.getCasas().clear();
                usuario1.getHoteles().clear();
                usuario1.getPiscinas().clear();
                usuario1.getPistas().clear();
                usuario1.getPropiedades().clear();
                usuario1.getHipotecado().clear();

                Juego.consolaNormal.imprimir("El jugador " + usuario1.getNombre() + " se ha declarado en bancarrota. Sus propiedades y fortuna pasan al jugador " + usuario2.getNombre() + ".\n");

            }
        }else{
            throw new Bancarrota("Accion Imposible: no se puede declarar en bancarrota a un usuario que ya está declarado en bancarrota");
        }

    }

    //Funcion para hipotecar propiedades
    public void hipotecarPropiedad(Usuario usuario1, String propiedad) throws Hipotecado, NoPerteneciente {
        int control = 0;
        for (int i = 0; i < usuario1.propiedades.size(); i++){
            if(usuario1.propiedades.get(i).getNombre().equals(propiedad)){
                if(usuario1.getPropiedades().get(i).getHipotecado()){
                    throw new Hipotecado("La propiedad ya está hipotecada\n");
                }else{
                    control = 1;
                    usuario1.getPropiedades().get(i).setHipotecado(true);
                    Solar s = (Solar) usuario1.getPropiedades().get(i);
                    try{
                        if(s.getCasas().size() > 0){
                            venderEdificio(usuario1, usuario1.getPropiedades().get(i).getNombre(), "casas", s.getCasas().size());
                            usuario1.casas.clear();
                        }
                        else if(s.getHoteles().size() > 0){
                            venderEdificio(usuario1, usuario1.getPropiedades().get(i).getNombre(), "hoteles",s.getHoteles().size());
                            usuario1.hoteles.clear();
                        }
                        else if(s.getPiscinas().size() > 0){
                            venderEdificio(usuario1, usuario1.getPropiedades().get(i).getNombre(), "piscinas",s.getPiscinas().size());
                            usuario1.piscinas.clear();
                        }
                        else if(s.getPistaDeportes().size() > 0){
                            venderEdificio(usuario1, usuario1.getPropiedades().get(i).getNombre(), "pistas",s.getPistaDeportes().size());
                            usuario1.pistas.clear();
                        }
                    }catch (Limite l){
                        Juego.consolaNormal.imprimir(l.getMessage());
                    }
                    usuario1.getHipotecado().add(usuario1.getPropiedades().get(i));
                    usuario1.setEsSolvente(true);
                    try {
                        usuario1.setFortuna(usuario1.getFortuna() + (usuario1.getPropiedades().get(i).getValor()/2));
                    }catch (Dinero d){
                        Juego.consolaNormal.imprimir(d.getMessage());
                    }
                    System.out.println("El usuario "+usuario1.getNombre()+" ha hipotecado la propiedad " +propiedad+ ". Recibe " +(usuario1.getPropiedades().get(i).getValor()/2)+" por la hipoteca.\n");
                }
            }
        }

        if(control == 0){
            throw new NoPerteneciente("El usuario no tiene la propiedad indicada\n");
        }

    }
    //Funcion para deshipotecar propiedades
    public void deshipotecarPropiedad(Usuario usuario1, String propiedad) throws Hipotecado, NoPerteneciente{
        int control = 0;
        for (int i = 0; i < usuario1.propiedades.size(); i++){
            if(usuario1.propiedades.get(i).getNombre().equals(propiedad)){
                if(!usuario1.getPropiedades().get(i).getHipotecado()){
                    throw new Hipotecado("La propiedad no está hipotecada\n");
                }else{
                    control = 1;
                    usuario1.getPropiedades().get(i).setHipotecado(false);
                    usuario1.getHipotecado().remove(usuario1.getPropiedades().get(i));
                    try{
                        usuario1.setFortuna(usuario1.getFortuna() - ((usuario1.getPropiedades().get(i).getValor()/2) + (float)(0.1*(usuario1.getPropiedades().get(i).getValor()/2))));
                        Juego.consolaNormal.imprimir("El usuario "+usuario1.getNombre()+" ha deshipotecado la propiedad "+propiedad+". Paga "+((usuario1.getPropiedades().get(i).getValor()/2) + (float)(0.1*(usuario1.getPropiedades().get(i).getValor()/2))) +"\n");
                    }catch (Dinero d){
                        Juego.consolaNormal.imprimir(d.getMessage());
                    }
                }
            }
        }
        if(control == 0){
            throw new NoPerteneciente("El usuario no tiene la propiedad indicada\n");
        }

    }
    //Funcion para vender edificios
    public void venderEdificio(Usuario usuario1,String propiedad,String tipo, int edificios) throws Limite, NoPerteneciente {
        if(edificios >= 0){
            int control = 0;
            for (int i = 0; i < usuario1.getPropiedades().size(); i++){
                if(usuario1.getPropiedades().get(i).getNombre().equals(propiedad)){
                    Solar s = (Solar) usuario1.getPropiedades().get(i);
                    if(tipo.equals("casa") && s.getCasas().size() >= edificios){
                        if(s.getCasas().size() - edificios >= 0){
                            try{
                                usuario1.setFortuna(usuario1.getFortuna() + edificios * s.getValorCasa()/2);
                                int contador = 0;
                                while(contador != edificios){
                                    s.getCasas().remove(0);
                                    usuario1.casas.remove(0);
                                    contador += 1;
                                }
                                control = 1;
                                Juego.consolaNormal.imprimir("El usuario "+usuario1.getNombre()+" ha vendido "+ edificios + " casas.\n");
                            }catch (Dinero d){
                                Juego.consolaNormal.imprimir(d.getMessage());
                            }

                        }
                        else {
                            throw new Limite("El usuario no posee tantas casas como las que desea vender.\n");
                        }
                    }
                    else if(tipo.equals("hotel") && s.getHoteles().size() >= edificios){
                        if(s.getHoteles().size() - edificios >= 0){
                            try{
                                usuario1.setFortuna(usuario1.getFortuna() + edificios * s.getValorHotel()/2);
                                int contador = 0;
                                while(contador != edificios){
                                    s.getHoteles().remove(0);
                                    usuario1.hoteles.remove(0);
                                    contador += 1;
                                }

                                control = 1;
                                Juego.consolaNormal.imprimir("El usuario "+usuario1.getNombre()+" ha vendido "+ edificios + " hoteles.\n");
                            }catch (Dinero d){
                                Juego.consolaNormal.imprimir(d.getMessage());
                            }
                        }
                        else {
                            throw new Limite("El usuario no posee tantos hoteles como desea vender.\n");
                        }
                    }
                    else if(tipo.equals("piscina") && s.getPiscinas().size() >= edificios){
                        if(s.getPiscinas().size() - edificios >= 0){
                            try{
                                usuario1.setFortuna(usuario1.getFortuna() + edificios * s.getValorPiscina()/2);
                                int contador = 0;
                                while(contador != edificios){
                                    s.getPiscinas().remove(0);
                                    usuario1.piscinas.remove(0);
                                    contador += 1;
                                }
                                control = 1;
                                Juego.consolaNormal.imprimir("El usuario "+usuario1.getNombre()+" ha vendido "+ edificios + " piscinas.\n");
                            }catch (Dinero d){
                                Juego.consolaNormal.imprimir(d.getMessage());
                            }
                        }
                        else{
                            throw new Limite("El usuario no posee tantas piscinas como desea vender.\n");
                        }
                    }
                    else if(tipo.equals("pista") && s.getPistaDeportes().size() >= edificios){
                        if(s.getPistaDeportes().size() - edificios >= 0){
                            try{
                                usuario1.setFortuna(usuario1.getFortuna() + edificios * s.getValorPistaDeporte()/2);
                                int contador = 0;
                                while(contador != edificios){
                                    s.getPistaDeportes().remove(0);
                                    usuario1.pistas.remove(0);
                                    contador += 1;
                                }
                                control = 1;
                                Juego.consolaNormal.imprimir("El usuario "+usuario1.getNombre()+" ha vendido "+ edificios + " pistas.\n");
                            }catch (Dinero d){
                                Juego.consolaNormal.imprimir(d.getMessage());
                            }

                        }else{
                            throw new Limite("El usuario no posee tantas pistas como las que desea vender.\n");
                        }
                    }
                }
            }
            if(control == 0){
                throw new NoPerteneciente("El usuario no tiene el edificio indicado en su propiedad\n");
            }
        }else{
            throw new Limite("No se puede vender un número de edificios igual o menor que 0\n");
        }


    }

    //Funcion para hacer pagos entre jugador y jugador o para pagar multas e impuestos
    public void transeferirDinero(Usuario usuario1,Usuario usuario2, float cantidad){
        try{
            usuario1.setFortuna(usuario1.getFortuna() - cantidad);
            usuario1.setGasto(cantidad);
            usuario2.setFortuna(usuario2.getFortuna() + cantidad);
            /*
            //ESTO SE QUEDARÍA EN ACTIVAR CASILLA
            if(usuario1.getAv().getPosicion().getTipo().equals("Servicios") ||usuario1.getAv().getPosicion().getTipo().equals("Transportes")||usuario1.getAv().getPosicion().getTipo().equals("Solar")){
                usuario1.getAv().getPosicion().getPropiedad().setRentabilidad(cantidad);
            }*/

            Juego.consolaNormal.imprimir("\nEl usuario ha pagado "+ cantidad);
        }catch (Dinero d){
            Juego.consolaNormal.imprimir(d.getMessage());
            while(usuario1.getFortuna() - cantidad < 0 && !usuario1.getBancarrota()){
                Scanner scan = new Scanner(System.in);
                String opcion;
                Juego.consolaNormal.imprimir("Fortuna: "+usuario1.getFortuna()+"; Cantidad a pagar: "+cantidad+" "+(usuario1.getFortuna() - cantidad));
                Juego.consolaNormal.imprimir("\nEl usuario no tiene suficiente dinero para realizar la transacción. ¿Desea hipotecar alguna propiedad (hipotecar) o declararse en bancarrota (bancarrota)?");
                opcion = scan.nextLine();
                String[] comando = opcion.split(" ");
                if (!comando[0].equals("hipotecar") && !comando[0].equals("bancarrota")){
                    do{
                        Juego.consolaNormal.imprimir("\nOPCIÓN INCORRECTA");
                        Juego.consolaNormal.imprimir("\nEl usuario no tiene suficiente dinero para realizar la transacción. ¿Desea hipotecar alguna propiedad (hipotecar) o declararse en bancarrota (bancarrota)?");
                        opcion = scan.next();
                        comando = opcion.split(" ");
                    }while(!comando[0].equals("hipotecar") && !comando[0].equals("bancarrota"));

                }else{
                    if(comando[0].equals("hipotecar")){
                        String propiedad;
                        try{
                            System.out.print("Indique la propieadad a hipotecar\n");
                            propiedad = scan.nextLine();
                            hipotecarPropiedad(usuario1, propiedad);
                        }catch (Hipotecado h){
                            Juego.consolaNormal.imprimir(h.getMessage());
                        }catch (NoPerteneciente np){
                            Juego.consolaNormal.imprimir(np.getMessage());
                        }

                    }else{
                        try{
                            bancarrota(usuario1, usuario2);
                        }catch (Bancarrota a){
                            Juego.consolaNormal.imprimir(a.getMessage());
                        }
                    }
                }
            }
        }
    }
    //Funcion para dar el dinero del bote del parking al jugador que le toque y establecer el bote a 0
    public void transeferirDinero(Parking parking){

        Juego.consolaNormal.imprimir("Bote: "+parking.getBote());
        this.setGanadoParking(parking.getBote());
        try{
            this.setFortuna(this.fortuna + parking.getBote());
            parking.setBote(0);
        }catch (Dinero d){
            Juego.consolaNormal.imprimir(d.getMessage());
        }

    }
    //Funcion para pagar la multa o impuesto y metiendo ese dinero en el bote del parking
    public void apagar(Parking parking){
        Impuesto i = (Impuesto) this.av.getPosicion();
        this.fortuna-= i.getApagar();
        this.gasto += i.getApagar();
        parking.setBote(parking.getBote()+ i.getApagar());
        Juego.consolaNormal.imprimir("Bote del Parking " + parking.getBote());
    }
    //Funciones para saber si tienes las propiedades de un grupo
    public boolean propGrupo(Grupo grupo){
        boolean valor = true;
        for (int i = 0; i < grupo.getPropiedades().size(); i++){
            if (!this.propiedades.contains(grupo.getPropiedades().get(i))) {
                valor = false;
            }
        }
        return valor;
    }
    public int transGrupo(Grupo grupo){
        //Aquí devolvemos la cantidad de propiedades de tipo transporte que tiene un usuario
        int valor = 0;
        for (int i = 0; i < grupo.getPropiedades().size(); i++){
            if (!this.propiedades.contains(grupo.getPropiedades().get(i))) {
                valor += 1;
            }
        }
        return valor;
    }
    public int transServicio(Grupo grupo){
        //Aquí devolvemos la cantidad de propiedades de tipo servicio que tiene un usuario
        int valor = 0;
        for (int i = 0; i < grupo.getPropiedades().size(); i++){
            if (!this.propiedades.contains(grupo.getPropiedades().get(i))) {
                valor += 1;
            }
        }
        return valor;
    }

    public void listarTratos(){
        for(int i=0; i<tratos.size(); i++){
            Juego.consolaNormal.imprimir("\n" + tratos.get(i).toString());
        }
    }

    @Override
    public String toString() {
        String r="";
        r+="\n Nombre:" +this.nombre;
        r+="\n Fortuna:"+this.fortuna;
        r+="\n Avatar:" +this.av.getTipo();
        r+="\n Propiedades:";
        if(!this.propiedades.isEmpty()){
            r+="[ ";
            for(int i = 0; i < this.propiedades.size(); i++){
                r+=propiedades.get(i).getNombre() + ",";
            }
            r+="]";
        }else{
            r+=" ninguna";
        }
        r+="\n Hipotecas:";
        if(!this.hipotecado.isEmpty()){
            for(int i = 0; i < this.hipotecado.size(); i++){
                r+="  * " + this.hipotecado.get(i).getNombre();
            }
        }else {
            r += " ninguna";
        }
        r+="\n Edificios: \n";
        r += "Casas:";
        if(!this.casas.isEmpty()){
            r += "[";
            for (int i = 0; i< this.casas.size(); i++){
                r += this.casas.get(i).getId();
            }
            r += "]\n";
        }else{
            r += "Ninguna\n";
        }
        r += "Hoteles:";
        if(!(this.hoteles.isEmpty())){
            r += "[";
            for (int i = 0; i< this.hoteles.size(); i++){
                r += this.hoteles.get(i).getId();
            }
            r += "]\n";
        }else{
            r += "Ninguna\n";
        }
        r += "Piscinas:";
        if(!(this.piscinas.isEmpty())){
            r += "[";
            for (int i = 0; i< this.piscinas.size(); i++){
                r += this.piscinas.get(i).getId();
            }
            r += "]\n";
        }else{
            r += "Ninguna\n";
        }
        r += "Pistas:";
        if(!(this.pistas.isEmpty())){
            r += "[";
            for (int i = 0; i< this.pistas.size(); i++){
                r += this.pistas.get(i).getId();
            }
            r += "]\n";
        }else{
            r += "Ninguna\n";
        }

        return r;
    }
}
