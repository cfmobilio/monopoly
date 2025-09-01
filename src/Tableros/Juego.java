package Tableros;

import Excepciones.AI.*;
import Excepciones.AI.Propiedad.E_Propiedad;
import Excepciones.AI.Propiedad.Hipotecado;
import Excepciones.AI.Propiedad.NoPerteneciente;
import Excepciones.FR.Dinero;
import Excepciones.FR.Fuera_Rango;
import Excepciones.FR.Limite;
import Excepciones.FR.Nombre;
import Interfaces.Comando;
import Interfaces.ConsolaNormal;
import Tableros.Propiedades.Propiedad;
import Tableros.Propiedades.Servicio;
import Tableros.Propiedades.Solar;
import Tableros.Propiedades.Transporte;
import Tratos.Trato;
import Usuarios.Avatares.Coche;
import Usuarios.Avatares.Pelota;
import Usuarios.Avatares.Usuario;
import Usuarios.Avatares.Avatar;

import java.util.ArrayList;
import java.util.Scanner;

public class Juego implements Comando {
    private ArrayList<Usuario> usuarios;
    private ArrayList<Avatar> avatares;
    private Tablero tablero;
    private boolean acabarTurno;
    private boolean victoria;
    public static ConsolaNormal consolaNormal = new ConsolaNormal();
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //GETTERS
    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }
    public ArrayList<Avatar> getAvatares() {
        return avatares;
    }
    public boolean isAcabarTurno() {
        return acabarTurno;
    }
    public Tablero getTablero() {
        return tablero;
    }

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //SETTERS
    public void setUsuarios(ArrayList<Usuario> usuarios) {
        this.usuarios = usuarios;
    }
    public void setAvatares(ArrayList<Avatar> avatares) {
        this.avatares = avatares;
    }
    public void setTablero(Tablero tablero) {
        this.tablero = tablero;
    }
    public void setAcabarTurno(boolean acabarTurno) {
        this.acabarTurno = acabarTurno;
    }
    public void setVictoria(boolean victoria){this.victoria=victoria;}

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //CONSTRUCTORES
    public Juego(int precio){
        //Primero creamos los usuarios (incluido banca) y sus avatares, pues estos son necesarios para crear el Tablero
        //La fortuna y las propiedades se las asignamos dentro de la clase tablero.
        ArrayList<Usuario> usuario= new ArrayList<>();
        ArrayList<Avatar> avatares= new ArrayList<>();
        this.usuarios=usuario;
        this.avatares = avatares;

        this.victoria = false;

        consolaNormal.imprimir("Bienvenido a Monopoly!\n");
        Usuario banco = new Usuario(1000000000);
        int n = consolaNormal.leer_e("Inserte el numero de jugadores\n");

        if(n<2){
            while(n<2){
                n = consolaNormal.leer_e("El número mínimo de usuarios para una partida es de dos. Por favor, inserte otra vez el número de usuarios");
            }
        }

        if(n>6){
            while(n>6){
                n = consolaNormal.leer_e("El número máximo de usuarios para una partida es de seis. Por favor, inserte otra vez el número de usuarios");
            }
        }

        for (int i=0;i<n;i++){
            String nombre = consolaNormal.leer("Inserte el nombre del Jugador\n");
            String avatar = consolaNormal.leer("Introduzca el tipo de avatar\n");
            try{
                Usuario user= new Usuario (nombre,avatar,1,1);
                user.setNumero(i);
                avatares.add(user.getAv());
                this.usuarios.add(user);

            }catch (Nombre nom){
                while((!avatar.equals("coche")) && (!avatar.equals("pelota")) && (!avatar.equals("esfinge")) && (!avatar.equals("sombrero"))){
                    consolaNormal.imprimir("Le recordamos que los tipos de avatares son los siguientes: coche, pelota, esfinge, sombrero");
                    avatar = consolaNormal.leer("El avatar seleccionado es incorrecto. Introduzca el tipo de avatar");

                    try{
                        Usuario user= new Usuario (nombre,avatar,1,1);
                        user.setNumero(i);
                        avatares.add(user.getAv());
                        this.usuarios.add(user);

                    }catch (Nombre nombre1){
                        consolaNormal.imprimir("ERROR");
                    }
                }

            }
        }

        //Tablero tablero = new Tablero(avatares, banco, precio, (int) (precio*0.1));
        Tablero tablero = new Tablero(avatares, banco, precio);
        this.tablero = tablero;

        consolaNormal.imprimir(""+n);

        for (int i=0;i<n;i++){
            try{
                usuarios.get(i).setFortuna(banco.fortuna(banco));
            }catch (Dinero d){
                consolaNormal.imprimir(d.getMessage());
            }
        }

        int i=0;
        this.acabarTurno=false;
        while(!victoria){
            while(!acabarTurno){
                try {
                    menu(this.getUsuarios().get(i),banco);
                }catch (Excepciones.FR.Comando comando){
                    consolaNormal.imprimir(comando.getMessage());
                }
            }
            incrementarPrecio();
            for(int j=0; j<this.usuarios.get(i).getTratos().size(); j++){
                if(this.getUsuarios().get(i).getTratos().get(j).getNturnos()>0){
                    this.getUsuarios().get(i).getTratos().get(j).setNturnos(this.getUsuarios().get(i).getTratos().get(j).getNturnos()-1);
                }
            }
            if (i < this.usuarios.size() - 1) {
                i++;
            } else if (i == this.usuarios.size() - 1) {
                i = 0;
            }
            acabarTurno=false;
        }


    }

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //FUNCIONALIDADES ADICIONALES
    public void menu(Usuario usuario, Usuario banco) throws Excepciones.FR.Comando {
        //Declaración de variables
        String opcion;
        Scanner scan = new Scanner(System.in);
        //Mensajes
        consolaNormal.imprimir("Seleccione una opción:\n");
        consolaNormal.imprimir("Obtener información del jugador (jugador)\n");
        consolaNormal.imprimir("Listar jugadores (listar jugadores)\n");
        consolaNormal.imprimir("Listar avatares (listar avatares)\n");
        consolaNormal.imprimir("Listar edificios edificios (listar edificios)\n");
        consolaNormal.imprimir("Listar edificios construidos en un grupo (listar edificios grupo)\n");
        consolaNormal.imprimir("Lanzar los dados (lanzar dados)\n");
        consolaNormal.imprimir("Acabar turno (acabar turno)\n");
        //Comprobar si el usuario está en la carcel
        if(usuario.getAv().getInCarcel()){
            consolaNormal.imprimir("Salir de la carcel (salir carcel)\n");
        }
        consolaNormal.imprimir("Describir una casilla (describir nombrecasilla)\n");
        consolaNormal.imprimir("Describir un jugador (describir jugador nombre)\n");
        consolaNormal.imprimir("Describir un avatar (describir avatar nombre)\n");
        consolaNormal.imprimir("Comprar una propiedad (comprar nombrepropiedad)\n");
        consolaNormal.imprimir("Construir un edificio (edificar tipo de edificacion)\n");
        consolaNormal.imprimir("Vender edificios (vender tipo propiedad cantidad)\n");
        consolaNormal.imprimir("Hipotecar una propiedad (hipotecar nombrepropiedad)\n");
        consolaNormal.imprimir("Deshipotecar una propiedad (deshipotecar nombrepropiedad)\n");
        consolaNormal.imprimir("Declararse en bancarrota (bancarrota)\n");
        consolaNormal.imprimir("Listar propiedades en venta (listar enventa)\n");
        consolaNormal.imprimir("Mostrar estadisticas de un jugador (estadisticas jugador)\n");
        consolaNormal.imprimir("Mostrar estadisticas del juego (estadisticas)\n");
        consolaNormal.imprimir("Cambiar el modo de movimiento del avatar (cambiar modo)\n");
        consolaNormal.imprimir("Proponer Trato (trato usuario propiedad1 dinero_a_dar propiedad2 dinero_a_recibir propiedad3 nTurnos)\n");
        consolaNormal.imprimir("Listar todos los tratos que tengas(listar tratos)\n");
        consolaNormal.imprimir("Aceptar trato (aceptar trato id)\n");
        opcion = consolaNormal.leer("Ver el tablero (ver tablero)\n");

        String[] comando = opcion.split(" ");

        switch (comando[0]){
            case "jugador":
                jugador(usuario);
                espera();
                break;

            case "listar":
                switch (comando[1]){
                    case "jugadores":
                        ljugadores();
                        break;
                    case "avatares":
                        lavatares();
                        break;
                    case "enventa":
                        enventa(banco);
                        break;
                    case "edificios":
                        if (comando.length == 2) {
                            edificios(tablero);
                        }else{
                            edificiosgrupo(tablero,comando[2]);
                        }
                        break;
                    case "tratos":
                        usuario.listarTratos();
                        break;
                    default:
                        consolaNormal.imprimir("Comando Incorrecto");
                }
                espera();
                break;

            case "lanzar":
                switch (comando[1]){
                    case "dados":
                        if(usuario.getEsSolvente()) {
                            consolaNormal.imprimir("El jugador puede lanzar dados");

                            if(usuario.getAv().getPararse() == 0){
                                if (usuario.getVecesTiradas() <  usuario.getVecesPosibles()) {
                                    if(usuario.getAv().isModo() && usuario.getVecesPosibles()<4){
                                        lanzardados_avanzado(usuario,tablero);
                                    }else{
                                        usuario.getAv().setModo(false);
                                        lanzardados(usuario,tablero);
                                    }
                                } else if (usuario.getVecesTiradas() >= usuario.getVecesPosibles()) {
                                    consolaNormal.imprimir("El usuario ya ha tirado todas las veces posibles");
                                }
                            }else{
                                consolaNormal.imprimir("El usuario no puede moverse. Le quedan todavía "+usuario.getAv().getPararse()+" turnos parado en la casilla actual\n");
                            }

                        }else{
                            consolaNormal.imprimir("El jugador no puede lanzar dados");
                            }
                        break;
                    default:
                        consolaNormal.imprimir("Comando Incorrecto");
                }
                espera();
                break;

            case "acabar":
                switch (comando[1]){
                    case "turno":
                        if((usuario.getEsSolvente()) &&(usuario.getVecesTiradas() == usuario.getVecesPosibles())) {
                            this.acabarTurno = true;
                            usuario.setVecesTiradas(0);
                            usuario.setGasto(0);

                            usuario.getAv().setCompra(false);
                            consolaNormal.imprimir("El turno deja de ser de "+usuario.getNombre());
                        }else if(usuario.getAv().getPararse() > 0){
                            this.acabarTurno = true;
                            usuario.getAv().setPararse(usuario.getAv().getPararse() - 1);
                            usuario.setVecesTiradas(0);
                            usuario.setGasto(0);
                            usuario.getAv().setCompra(false);
                            consolaNormal.imprimir("El turno deja de ser de "+usuario.getNombre());
                        }
                        else{
                            consolaNormal.imprimir("El usuario no puede acabar su turno");
                        }
                        break;
                    default:
                        consolaNormal.imprimir("Comando Incorrecto");
                }
                espera();
                break;

            case "salir":
                switch (comando[1]){
                    case "carcel":
                        usuario.getAv().salirCarcel();
                        break;
                    default:
                        consolaNormal.imprimir("Comando Incorrecto");
                }
                espera();
                break;

            case "describir":
                if (comando[1].equals("jugador")){
                    if (comando.length == 3){
                        djugador(comando[2]);
                    }else{
                        consolaNormal.imprimir("Comando Incorrecto");
                    }
                }
                else if (comando[1].equals("avatar")) {
                    if(comando.length == 3){
                        davatar(comando[2].charAt(0));
                    }
                    else{
                        consolaNormal.imprimir("Comando Incorrecto");
                    }
                }else{
                    if(comando.length == 2){
                        dcasilla(comando[1]);
                    }
                    else{
                        consolaNormal.imprimir("Comando Incorrecto");
                    }
                }
                espera();
                break;

            case "comprar":
                if(usuario.getAv().isModo()){
                    if(usuario.getEsSolvente() && !usuario.getAv().isCompra()){
                        comprarpropiedad(usuario,banco,comando[1]);
                        usuario.getAv().setCompra(true);
                    }else{
                        consolaNormal.imprimir("El usuario ya ha efectuado la compra para este turno\n");
                    }
                }else{
                    comprarpropiedad(usuario,banco,comando[1]);
                }
                espera();
                break;

            case "ver":
                switch (comando[1]){
                    case "tablero":
                        vertablero();
                        break;
                    default:
                        consolaNormal.imprimir("Comando Incorrecto");
                }
                espera();
                break;
            case "edificar":
                compraredificio(usuario,banco,comando[1]);
                espera();
                break;
            case "vender":
                if(comando.length == 4){
                    int cantidad = Integer.parseInt(comando[3]);
                    venderedificio(usuario, banco, comando[1], comando[2], cantidad);
                }
                break;
            case "cambiar":
                switch(comando[1]){
                    case "modo":
                        if(usuario.getAv().getTipo().equals("coche") || usuario.getAv().getTipo().equals("pelota")){
                            cambiarmodo(usuario);
                        }else{
                            consolaNormal.imprimir("El usuario no puede cambiar a modo avanzado porque no se trata de un coche o una pelota\n");
                        }
                        break;
                    default:
                        consolaNormal.imprimir("Comando incorrecto\n");
                }
                espera();
                break;
            case "estadisticas":
                if(comando.length == 1){
                    tablero.estadisticas_generales();
                }
                else{
                    estadisticas_jugador(comando[1]);
                }
                espera();
                break;
            case "hipotecar":
                if(comando.length == 1){
                    consolaNormal.imprimir("Indicar el nombre de la propiedad a hipotecar\n");
                }else{
                    try{
                        usuario.hipotecarPropiedad(usuario,comando[1]);
                    }catch (Hipotecado h){
                        consolaNormal.imprimir(h.getMessage());
                    }
                    catch(NoPerteneciente n){
                        consolaNormal.imprimir(n.getMessage());
                    }
                }
                espera();
                break;
            case "deshipotecar":
                if(!comando[1].isEmpty()){
                    try{
                        usuario.deshipotecarPropiedad(usuario,comando[1]);
                    }catch (Hipotecado h){
                        consolaNormal.imprimir(h.getMessage());
                    }
                    catch(NoPerteneciente n){
                        consolaNormal.imprimir(n.getMessage());
                    }
                }else{
                    consolaNormal.imprimir("Indicar el nombre de la propiedad a deshipotecar\n");
                }
                espera();
                break;
            case "bancarrota":
                try{
                    usuario.bancarrota(usuario,banco);
                }catch (Bancarrota a){
                    consolaNormal.imprimir(a.getMessage());
                }
                int n = this.usuarios.size();
                String usuarioGanador="";
                for(int i=0; i<this.usuarios.size(); i++){
                    if(this.usuarios.get(i).getBancarrota()){
                        n--;
                    }else{
                        usuarioGanador = this.usuarios.get(i).getNombre();
                    }
                }
                if(n==1){
                    this.victoria = true;
                    consolaNormal.imprimir("El usuario " + usuarioGanador + " ha ganado la partida, no quedan mas jugadores");
                    this.acabarTurno=true;
                }
                break;
            case "trato":
                //Como pedir un Trato
                /*
                Trato <NombreUsuario> <propiedad1> por <propiedad2>
                Trato <NombreUsuario> <propiedad1> por <cantidad>
                Trato <NombreUsuario> <cantidad> por <propiedad1>
                Trato <NombreUsuario> <propiedad1> y <cantidad> por <propiedad2>
                Trato <NombreUsuario> <propiedad1> por <propiedad2> y <cantidad>
                Trato <NombreUsuario> <propiedad1> por <propiedad2> y <propiedad3> <nTurnos>
                */
                try{
                    switch (comando.length){
                        case 5:
                            if(esNum(comando[2])){
                                proponerTrato(usuario, comando[1], "", Float.parseFloat(comando[2]), comando[4], 0, "", 0, 5);
                            }else if(esNum(comando[4])){
                                proponerTrato(usuario,comando[1], comando[2], 0, "", Float.parseFloat(comando[4]), "", 0, 5);
                            }else{
                                proponerTrato(usuario,comando[1], comando[2], 0, comando[4], 0, "", 0, 5);
                            }
                            break;
                        case 7:
                            if(esNum(comando[5])){
                                proponerTrato(usuario,comando[1], comando[2], Float.parseFloat(comando[4]), comando[6], 0, "", 0, 7);
                            }else{
                                proponerTrato(usuario,comando[1], comando[2], 0, comando[4], Float.parseFloat(comando[6]), "", 0, 7);
                            }
                            break;
                        case 8:
                            proponerTrato(usuario,comando[1], comando[2], 0, comando[4], 0, comando[6], Integer.parseInt(comando[7]), 8);
                            break;
                    }

                    break;
                }catch (E_Usuario a){
                    consolaNormal.imprimir(a.getMessage());
                }catch (E_Propiedad e){
                    consolaNormal.imprimir(e.getMessage());
                }
                catch (Dinero r){
                    consolaNormal.imprimir(r.getMessage());
                }
                espera();
                break;
            case "aceptar":
                if(comando[1].equals("trato")){
                    if(comando[2]!=null){
                        try {
                            aceptarTrato(usuario, comando[2]);
                        }catch (Accion_Imposible a){
                            consolaNormal.imprimir(a.getMessage());
                        }catch (Dinero d){
                            consolaNormal.imprimir(d.getMessage());
                        }
                    }
                }
                espera();
                break;
            default:
                consolaNormal.imprimir("Comando incorrecto\n");
                espera();
        }

        //Tras llevar a cabo la acción, informamos de la situación bancaria del usuario
        consolaNormal.imprimir(usuario.situacion_bancaria());

    }
    private boolean esNum(String n){
        try{
            float f= Float.parseFloat(n);
            return true;
        }catch(NumberFormatException e){
            return false;
        }
    }
    public void menu_avanzado(Usuario usuario, Usuario banco) throws Excepciones.FR.Comando {
        //Declaración de variables
        String opcion;
        Scanner scan = new Scanner(System.in);
        //Mensajes
        consolaNormal.imprimir("Seleccione una opción:\n");
        consolaNormal.imprimir("Obtener información del jugador (jugador)\n");
        consolaNormal.imprimir("Listar jugadores (listar jugadores)\n");
        consolaNormal.imprimir("Listar avatares (listar avatares)\n");
        consolaNormal.imprimir("Listar edificios edificios (listar edificios)\n");
        consolaNormal.imprimir("Listar edificios construidos en un grupo (listar edificios grupo)\n");
        //Comprobar si el usuario está en la carcel
        if(usuario.getAv().getInCarcel()){
            consolaNormal.imprimir("Salir de la carcel (salir carcel)\n");
        }
        consolaNormal.imprimir("Describir una casilla (describir nombrecasilla)\n");
        consolaNormal.imprimir("Describir un jugador (describir jugador nombre)\n");
        consolaNormal.imprimir("Describir un avatar (describir avatar nombre)\n");
        consolaNormal.imprimir("Comprar una propiedad (comprar nombrepropiedad)\n");
        consolaNormal.imprimir("Construir un edificio (edificar tipo de edificacion)\n");
        consolaNormal.imprimir("Vender edificios (vender tipo propiedad cantidad)\n");
        consolaNormal.imprimir("Hipotecar una propiedad (hipotecar nombrepropiedad)\n");
        consolaNormal.imprimir("Deshipotecar una propiedad (deshipotecar nombrepropiedad)\n");
        consolaNormal.imprimir("Declararse en bancarrota (bancarrota)\n");
        consolaNormal.imprimir("Listar propiedades en venta (listar enventa)\n");
        consolaNormal.imprimir("Mostrar estadisticas de un jugador (estadisticas jugador)\n");
        consolaNormal.imprimir("Mostrar estadisticas del juego (estadisticas)\n");
        consolaNormal.imprimir("Proponer Trato (trato usuario propiedad1 dinero_a_dar propiedad2 dinero_a_recibir propiedad3 nTurnos)\n");
        consolaNormal.imprimir("Listar todos los tratos que tengas(listar tratos)\n");
        consolaNormal.imprimir("Aceptar trato (aceptar trato id)\n");
        consolaNormal.imprimir("Continuar con la partida (continuar)\n");
        opcion = consolaNormal.leer("Ver el tablero (ver tablero)\n");


        String[] comando = opcion.split(" ");

        switch (comando[0]){
            case "jugador":
                jugador(usuario);
                espera();
                break;

            case "listar":
                switch (comando[1]){
                    case "jugadores":
                        ljugadores();
                        break;
                    case "avatares":
                        lavatares();
                        break;
                    case "enventa":
                        enventa(banco);
                        break;
                    case "edificios":
                        if (comando.length == 2) {
                            edificios(tablero);
                        }else{
                            edificiosgrupo(tablero,comando[2]);
                        }
                        break;
                    case "tratos":
                        usuario.listarTratos();
                        break;
                    default:
                        consolaNormal.imprimir("Comando Incorrecto");
                }
                espera();
                break;

            case "salir":
                switch (comando[1]){
                    case "carcel":
                        usuario.getAv().salirCarcel();
                        break;
                    default:
                        consolaNormal.imprimir("Comando Incorrecto");
                }
                espera();
                break;

            case "describir":
                if (comando[1].equals("jugador")){
                    if (comando.length == 3){
                        djugador(comando[2]);
                    }else{
                        consolaNormal.imprimir("Comando Incorrecto");
                    }
                }
                else if (comando[1].equals("avatar")) {
                    if(comando.length == 3){
                        davatar(comando[2].charAt(0));
                    }
                    else{
                        consolaNormal.imprimir("Comando Incorrecto");
                    }
                }else{
                    if(comando.length == 2){
                        dcasilla(comando[1]);
                    }
                    else{
                        consolaNormal.imprimir("Comando Incorrecto");
                    }
                }
                espera();
                break;

            case "comprar":
                if(usuario.getAv().isModo()){
                    if(usuario.getEsSolvente() && !usuario.getAv().isCompra()){
                        comprarpropiedad(usuario,banco,comando[1]);
                        usuario.getAv().setCompra(true);
                    }else{
                        consolaNormal.imprimir("El usuario ya ha efectuado la compra para este turno\n");
                    }
                }else{
                    comprarpropiedad(usuario,banco,comando[1]);
                }
                espera();
                break;

            case "ver":
                switch (comando[1]){
                    case "tablero":
                        vertablero();
                        break;
                    default:
                        consolaNormal.imprimir("Comando Incorrecto");
                }
                espera();
                break;
            case "edificar":
                compraredificio(usuario,banco,comando[1]);
                espera();
                break;
            case "vender":
                if(comando.length == 4){
                    int cantidad = Integer.parseInt(comando[3]);
                    venderedificio(usuario, banco, comando[1], comando[2], cantidad);
                }
                break;
            case "estadisticas":
                if(comando.length == 1){
                    tablero.estadisticas_generales();
                }
                else{
                    estadisticas_jugador(comando[1]);
                }
                espera();
                break;
            case "hipotecar":
                if(comando.length == 1){
                    consolaNormal.imprimir("Indicar el nombre de la propiedad a hipotecar\n");
                }else{
                    try{
                        usuario.hipotecarPropiedad(usuario,comando[1]);
                    }catch (Hipotecado h){
                        consolaNormal.imprimir(h.getMessage());
                    }
                    catch(NoPerteneciente n){
                        consolaNormal.imprimir(n.getMessage());
                    }
                }
                espera();
                break;
            case "deshipotecar":
                if(!comando[1].isEmpty()){
                    try{
                        usuario.deshipotecarPropiedad(usuario,comando[1]);
                    }catch (Hipotecado h){
                        consolaNormal.imprimir(h.getMessage());
                    }
                    catch(NoPerteneciente n){
                        consolaNormal.imprimir(n.getMessage());
                    }
                }else{
                    consolaNormal.imprimir("Indicar el nombre de la propiedad a deshipotecar\n");
                }
                espera();
                break;
            case "bancarrota":
                try{
                    usuario.bancarrota(usuario,banco);
                }catch (Bancarrota a){
                    consolaNormal.imprimir(a.getMessage());
                }
                int n = this.usuarios.size();
                String usuarioGanador="";
                for(int i=0; i<this.usuarios.size(); i++){
                    if(this.usuarios.get(i).getBancarrota()){
                        n--;
                    }else{
                        usuarioGanador = this.usuarios.get(i).getNombre();
                    }
                }
                if(n==1){
                    this.victoria = true;
                    consolaNormal.imprimir("El usuario " + usuarioGanador + " ha ganado la partida, no quedan mas jugadores");
                    this.acabarTurno=true;
                }
                break;
            case "trato":
                //Como pedir un Trato
                /*
                Trato <NombreUsuario> <propiedad1> por <propiedad2>
                Trato <NombreUsuario> <propiedad1> por <cantidad>
                Trato <NombreUsuario> <cantidad> por <propiedad1>
                Trato <NombreUsuario> <propiedad1> y <cantidad> por <propiedad2>
                Trato <NombreUsuario> <propiedad1> por <propiedad2> y <cantidad>
                Trato <NombreUsuario> <propiedad1> por <propiedad2> y <propiedad3> <nTurnos>
                */
                try{
                    switch (comando.length){
                        case 5:
                            if(esNum(comando[2])){
                                proponerTrato(usuario, comando[1], "", Float.parseFloat(comando[2]), comando[4], 0, "", 0, 5);
                            }else if(esNum(comando[4])){
                                proponerTrato(usuario,comando[1], comando[2], 0, "", Float.parseFloat(comando[4]), "", 0, 5);
                            }else{
                                proponerTrato(usuario,comando[1], comando[2], 0, comando[4], 0, "", 0, 5);
                            }
                            break;
                        case 7:
                            if(esNum(comando[5])){
                                proponerTrato(usuario,comando[1], comando[2], Float.parseFloat(comando[4]), comando[6], 0, "", 0, 7);
                            }else{
                                proponerTrato(usuario,comando[1], comando[2], 0, comando[4], Float.parseFloat(comando[6]), "", 0, 7);
                            }
                            break;
                        case 8:
                            proponerTrato(usuario,comando[1], comando[2], 0, comando[4], 0, comando[6], Integer.parseInt(comando[7]), 8);
                            break;
                        default:
                            consolaNormal.imprimir("Comando Incorrecto");
                    }

                    break;
                }catch (E_Usuario a){
                    consolaNormal.imprimir(a.getMessage());
                }catch (E_Propiedad e){
                    consolaNormal.imprimir(e.getMessage());
                }
                catch (Dinero r){
                    consolaNormal.imprimir(r.getMessage());
                }
                espera();
                break;
            case "aceptar":
                if(comando[1].equals("trato")){
                    if(comando[2]!=null){
                        try {
                            aceptarTrato(usuario, comando[2]);
                        }catch (Accion_Imposible a){
                            consolaNormal.imprimir(a.getMessage());
                        }catch (Dinero d){
                            consolaNormal.imprimir(d.getMessage());
                        }
                    }
                }
                espera();
                break;
            case "continuar":
                break;
            default:
                consolaNormal.imprimir("Comando incorrecto\n");
        }

        //Tras llevar a cabo la acción, informamos de la situación bancaria del usuario
        consolaNormal.imprimir(usuario.situacion_bancaria());

    }

    public void proponerTrato(Usuario origen, String Usuario, String propiedad1, float cantidad_dar, String propiedad2, float cantidad_recibir, String propiedad3, int nTurnos, int comandos) throws E_Propiedad, E_Usuario, Dinero {
        if(!propiedad1.equals("")){
            if(propiedad1.equals(propiedad2)|| propiedad1.equals(propiedad3)){
                throw new E_Propiedad("Las propiedades no pueden tener el mismo nombre");
            }
        }
        int j=-1;
        for(int i=0; i<this.usuarios.size(); i++){
            if(this.usuarios.get(i).getNombre().equals(Usuario)){
                j=i;
            }
        }
        if(j==-1){
            throw new E_Usuario("No existe ese usuario");
        }
        int k=-1;
        if(!propiedad1.equals("")){
            for(int i=0; i<origen.getPropiedades().size(); i++){
                if(origen.getPropiedades().get(i).getNombre().equals(propiedad1)){
                    k=i;
                }
            }
            if(k==-1){
                throw new E_Propiedad("No tienes esa propiedad o no existe");
            }
        }
        if(cantidad_dar>origen.getFortuna()){
            throw new Dinero("No tienes suficiente fortuna");
        }
        int l=-1;
        if(!propiedad2.equals("")){
            for(int i=0; i<this.usuarios.get(j).getPropiedades().size(); i++){
                if(this.usuarios.get(j).getPropiedades().get(i).getNombre().equals(propiedad2)){
                    l=i;
                }
            }
            if(l==-1){
                throw new E_Propiedad("El usuario no tiene esa propiedad o no existe");
                //return;
            }
        }
        int m=-1;
        if(!propiedad3.equals("")){

            for(int i=0; i<this.usuarios.get(j).getPropiedades().size(); i++){
                if(this.usuarios.get(j).getPropiedades().get(i).getNombre().equals(propiedad3)){
                    m=i;
                }
            }
            if(m==-1){
                throw new E_Propiedad("El usuario no tiene esa propiedad o no existe");
                //consolaNormal.imprimir("El usuario no tiene esa propiedad o no existe\n");
                //return;
            }
        }
        switch (comandos){
            case 5:
                if(propiedad2.equals("")){
                    Trato nuevo = new Trato(origen, origen.getPropiedades().get(k), cantidad_recibir, usuarios.get(j));
                    usuarios.get(j).getTratos().add(nuevo);
                    consolaNormal.imprimir(nuevo.toString());
                }else if(propiedad1.equals("")){
                    Trato nuevo = new Trato(origen, cantidad_dar, usuarios.get(j).getPropiedades().get(l), usuarios.get(j));
                    usuarios.get(j).getTratos().add(nuevo);
                    consolaNormal.imprimir(nuevo.toString());
                }else{
                    Trato nuevo= new Trato (origen, origen.getPropiedades().get(j), this.usuarios.get(j).getPropiedades().get(k), this.usuarios.get(k));
                    usuarios.get(j).getTratos().add(nuevo);
                    consolaNormal.imprimir(nuevo.toString());
                }
                break;
            case 7:
                if(cantidad_recibir==0){
                    Trato nuevo = new Trato(origen, origen.getPropiedades().get(l), cantidad_recibir, this.usuarios.get(j).getPropiedades().get(k), this.usuarios.get(j));
                    usuarios.get(j).getTratos().add(nuevo);
                    consolaNormal.imprimir(nuevo.toString());
                }else{
                    Trato nuevo = new Trato(origen, origen.getPropiedades().get(l),this.usuarios.get(j).getPropiedades().get(k), cantidad_dar, this.usuarios.get(j));
                    usuarios.get(j).getTratos().add(nuevo);
                    consolaNormal.imprimir(nuevo.toString());
                }
                break;
            case 8:
                Trato nuevo = new Trato (origen, origen.getPropiedades().get(l), this.usuarios.get(j).getPropiedades().get(k), this.usuarios.get(j).getPropiedades().get(m), nTurnos, this.usuarios.get(j));
                usuarios.get(j).getTratos().add(nuevo);
                consolaNormal.imprimir(nuevo.toString());
                break;
        }
        consolaNormal.imprimir("Se ha creado el trato\n");
    }

    public void aceptarTrato(Usuario user, String id) throws E_Propiedad, E_Usuario, E_Trato, Dinero{
        int j=-1;
        for (int i=0; i<user.getTratos().size(); i++){
            if(user.getTratos().get(i).getId().equals(id)){
                j=i;
            }
        }
        if(j==-1){
            throw new E_Trato("No existe ese ID");
        }
        if(user.getTratos().get(j).getCantidad_dinero_recibir()>user.getFortuna()){
            throw new Dinero("No puedes aceptar el trato porque no tienes suficiente dinero\n");
        }
        if(user.getTratos().get(j).getCantidad_dinero_dar()>user.getTratos().get(j).getOrigen().getFortuna()){
            throw new Dinero("No puedes aceptar el trato porque el solicitante no tiene suficiente dinero\n");
        }
        if(!(user.getTratos().get(j).getPropiedad1()==null)){
            user.getTratos().get(j).getOrigen().getPropiedades().remove(user.getTratos().get(j).getPropiedad1());
            user.getTratos().get(j).getPropiedad1().setProtpietario(user);
            user.getPropiedades().add(user.getTratos().get(j).getPropiedad1());
        }
        if(!(user.getTratos().get(j).getPropiedad2()==null)){
            user.getPropiedades().remove(user.getTratos().get(j).getPropiedad2());
            user.getTratos().get(j).getOrigen().getPropiedades().add(user.getTratos().get(j).getPropiedad2());
            user.getTratos().get(j).getPropiedad2().setProtpietario(user.getTratos().get(j).getOrigen());
        }
        if(user.getTratos().get(j).getCantidad_dinero_recibir()!=0){
            user.transeferirDinero(user, user.getTratos().get(j).getOrigen(), user.getTratos().get(j).getCantidad_dinero_recibir());
        }
        if(user.getTratos().get(j).getCantidad_dinero_dar()!=0){
            user.transeferirDinero(user.getTratos().get(j).getOrigen(), user, user.getTratos().get(j).getCantidad_dinero_dar());
        }
        if(user.getTratos().get(j).getNturnos()!=0){
            Solar s = (Solar) user.getTratos().get(j).getPropiedad3();

        }
        user.getTratos().get(j).setEstado(true);
        consolaNormal.imprimir("Se ha aceptado el trato " + user.getTratos().get(j).getId() + "\n");
    }
    public void lanzardados_avanzado(Usuario usuario, Tablero tablero) {
        int v1 = consolaNormal.leer_e("Valor del primer dado: ");
        int v2 = consolaNormal.leer_e("Valor del segundo dado: ");
        boolean v = true;

        ArrayList<Integer> valores = usuario.getAv().lanzarDados(v1,v2);

        if(usuario.getAv() instanceof Pelota){
            valores.add(valores.get(0));
            valores.set(1,0);
            while(!valores.get(1).equals(valores.get(2))){
                if(!usuario.getAv().moverEnAvanzado(valores, tablero)){
                    try{
                        menu_avanzado(usuario, tablero.getBanco());
                    }catch (Excepciones.FR.Comando comando){
                        consolaNormal.imprimir(comando.getMessage());
                    }
                }
                valores.set(1,valores.get(1) + 1);
            }
        }else{
            v = usuario.getAv().moverEnAvanzado(valores, tablero);
        }
        
        while(!v){
            usuario.getAv().moverEnAvanzado(valores, tablero);
            try{
                menu_avanzado(usuario, tablero.getBanco());
            }catch (Excepciones.FR.Comando comando){
                consolaNormal.imprimir(comando.getMessage());
            }
            valores.set(1,valores.get(1) + 1);
        }
    }
    public void lanzardados(Usuario usuario, Tablero tablero) {
        int v1 = consolaNormal.leer_e("Valor del primer dado: ");
        int v2 = consolaNormal.leer_e("Valor del segundo dado: ");

        ArrayList<Integer> valores = usuario.getAv().lanzarDados(v1,v2);

        usuario.getAv().moverEnBasico(valores, tablero);
    }
    public void jugador(Usuario usuario){
        consolaNormal.imprimir(usuario.toString());
    }
    public void ljugadores(){
        for (int i = 0; i < usuarios.size(); i++){
            consolaNormal.imprimir(usuarios.get(i).toString());
        }
    }
    public void lavatares(){
        for (int i = 0; i < avatares.size(); i++){
            consolaNormal.imprimir(avatares.get(i).toString());
        }
    }
    public void comprarpropiedad(Usuario user, Usuario banca, String nombre){
        if(user.getAv().getPosicion().getNombre().equals(nombre)){
            if(user.getAv().getPosicion() instanceof Propiedad){
                try{
                    Propiedad p = (Propiedad) user.getAv().getPosicion();
                    p.comprarPropiedad(banca,user, nombre);
                    banca.getPropiedades().remove(p);
                    user.setDinertoInvertido(p.getValor());
                } catch (E_Propiedad e) {
                    consolaNormal.imprimir(e.getMessage());
                } catch (Dinero d) {
                    consolaNormal.imprimir(d.getMessage());
                } catch (Posicion p) {
                    consolaNormal.imprimir(p.getMessage());
                }

            }else{
                consolaNormal.imprimir("Esta casilla no es de tipo propiedad");
            }
        }else{
            consolaNormal.imprimir("El avatar no se encuentra en la propiedad indicada");
        }

    }
    public void compraredificio(Usuario user, Usuario banca, String tipo){
        if(user.getAv().getPosicion() instanceof Solar s){
            try {
                s.edificar(user, tablero, tipo);
            }catch (Fuera_Rango f){
                consolaNormal.imprimir(f.getMessage());
            }
            /*Propiedad p = (Propiedad) user.getAv().getPosicion();
            if(p.getPropietario().equals(user)){
                for (int i = 0; i < tablero.getGrupos().size(); i++){
                    if(tablero.getGrupos().get(i).getPropiedades().contains(p)){
                        if(tipo.equals("casa")){
                            if (tablero.getGrupos().get(i).siConstruirCasa(user.getAv(), user.getAv().getPosicion().getNombre())){
                                tablero.getGrupos().get(i).construirCasa(user.getAv(), user.getAv().getPosicion().getNombre(),banca);
                            }else{
                                consolaNormal.imprimir("Por algun motivo, el usuario no puede construir la casa\n");
                            }
                        } else if (tipo.equals("hotel")) {
                            if (tablero.getGrupos().get(i).siConstruirHotel(user.getAv(), user.getAv().getPosicion().getNombre())){
                                tablero.getGrupos().get(i).construirHotel(user.getAv(), user.getAv().getPosicion().getNombre(),banca);
                            }else{
                                consolaNormal.imprimir("Por algun motivo, el usuario no puede construir el hotel\n");
                            }
                        } else if (tipo.equals("piscina")) {
                            if (tablero.getGrupos().get(i).siConstruirPiscnia(user.getAv(), user.getAv().getPosicion().getNombre())){
                                tablero.getGrupos().get(i).construirPiscina(user.getAv(), user.getAv().getPosicion().getNombre(),banca);
                            }else{
                                consolaNormal.imprimir("Por algun motivo, el usuario no puede construir la piscina\n");
                            }
                        } else if (tipo.equals("pista")) {
                            if (tablero.getGrupos().get(i).siConstruirPistaDeporte(user.getAv(), user.getAv().getPosicion().getNombre())){
                                tablero.getGrupos().get(i).construirPistaDeporte(user.getAv(), user.getAv().getPosicion().getNombre(),banca);
                            }else{
                                consolaNormal.imprimir("Por algun motivo, el usuario no puede construir la pista de deporte\n");
                            }
                        }else{
                            consolaNormal.imprimir("No se puede consturir un edificio del tipo especificado\n");
                        }
                    }
                }
            }*/
        }else{
            consolaNormal.imprimir("Esta casilla no es de tipo propiedad");
        }
    }
    public void venderedificio(Usuario user, Usuario banca, String tipo, String propiedad,int cantidad){
        try{
            try {
                user.venderEdificio(user, propiedad, tipo, cantidad);
            }catch (NoPerteneciente np){
                consolaNormal.imprimir(np.getMessage());
            }
        }catch (Limite l){
            consolaNormal.imprimir(l.getMessage());
        }
    }
    public void dcasilla(String nom_casilla){
        int x = 0;
        for(int i = 0; i < 10; i++){
            if (tablero.getLados().get(0).get(i).getNombre().equals(nom_casilla)){
                consolaNormal.imprimir(tablero.getLados().get(0).get(i).toString());
                x += 1;
            }
        }
        for(int i = 0; i < 10; i++){
            if (tablero.getLados().get(1).get(i).getNombre().equals(nom_casilla)){
                consolaNormal.imprimir(tablero.getLados().get(1).get(i).toString());
                x += 1;
            }
        }
        for(int i = 0; i < 10; i++){
            if (tablero.getLados().get(2).get(i).getNombre().equals(nom_casilla)){
                consolaNormal.imprimir(tablero.getLados().get(2).get(i).toString());
                x += 1;
            }
        }
        for(int i = 0; i < 10; i++){
            if (tablero.getLados().get(3).get(i).getNombre().equals(nom_casilla)){
                consolaNormal.imprimir(tablero.getLados().get(3).get(i).toString());
                x += 1;
            }
        }
        if(x == 0){
            consolaNormal.imprimir("No existe una casilla con dicho nombre");
        }
    }
    public void djugador(String nom_jugador){
        int x = 0;
        for(int i = 0; i < usuarios.size(); i++){
            if (usuarios.get(i).getNombre().equals(nom_jugador)){
                consolaNormal.imprimir(usuarios.get(i).toString());
                x = 1;
            }
        }
        if(x == 0){
            consolaNormal.imprimir("El avatar no está registrado");
        }
    }
    public void davatar(char nom_avatar){
        int x = 0;
        for(int i = 0; i < avatares.size(); i++){
            if (avatares.get(i).getSymbol() == nom_avatar){
                consolaNormal.imprimir(avatares.get(i).toString());
                x = 1;
            }
        }
        if(x == 0){
            consolaNormal.imprimir("El avatar no está registrado");
        }
    }
    public void edificios(Tablero tablero){
        tablero.listarEdificios();
    }
    public void edificiosgrupo(Tablero tablero, String color){
        tablero.listarEdificiosGrupo(color);
    }
    public void enventa(Usuario banca){
        //Sabemos que el primer usuario creado será la banca
        ArrayList<Propiedad> propiedades = banca.getPropiedades();
        for(int i = 0; i < propiedades.size(); i++){
            consolaNormal.imprimir(propiedades.get(i).toString());
        }

    }
    public void vertablero(){
        consolaNormal.imprimir(tablero.toString());
    }
    public void incrementarPrecio(){
        int condicion = 1;
        for (int j=0; j < avatares.size(); j++){
            if(avatares.get(j).getVueltas() < 4){
                condicion = 0;
            }
        }
        if (condicion == 1){
            for(int i = 0; i < tablero.getBanco().getPropiedades().size(); i++){

                tablero.propiedades().get(i).incrementarValorPropiedad(tablero.getBanco().getPropiedades().get(i));
            }
            consolaNormal.imprimir("El precio de las propiedades incrementa un 5% a partir de ahora\n");
            for(int z = 0; z < avatares.size(); z++){
                avatares.get(z).setVueltas(avatares.get(z).getVueltas() - 4);
            }
        }
    }
    public void espera(){
        String espera = consolaNormal.leer("Pulse cualquier boton para continuar");
    }
    public void cambiarmodo(Usuario usuario){
        if(usuario.getAv().isModo()){
            consolaNormal.imprimir("Se reestablece el movimiento del avatar "+usuario.getAv().getSymbol()+", de tipo "+usuario.getAv().getTipo());
            usuario.getAv().setModo(false);
        }else{
            consolaNormal.imprimir("A partir de ahora el avatar "+usuario.getAv().getSymbol()+", de tipo "+usuario.getAv().getTipo()+", se moverá en modo avanzado.");
            usuario.getAv().setModo(true);
        }
    }
    public void estadisticas_jugador(String nombre){
        for(int i = 0; i < usuarios.size(); i++){
            if(usuarios.get(i).getNombre().equals(nombre)){
                consolaNormal.imprimir("dineroInvertido: "+usuarios.get(i).getDinertoInvertido());
                consolaNormal.imprimir("pagoTasasEImpuestos: "+usuarios.get(i).getPagoTasasImpuestos());
                consolaNormal.imprimir("pagoDeAlquileres: "+usuarios.get(i).getPagoAlquileres());
                consolaNormal.imprimir("cobroDeAlquileres: "+usuarios.get(i).getCobreAlquileres());
                consolaNormal.imprimir("pasarPorCasillaDeSalida: "+usuarios.get(i).getGanadoCasillaSalida());
                consolaNormal.imprimir("premiosInversionesOBote: "+usuarios.get(i).getGanadoParking());
                consolaNormal.imprimir("vecesEnLaCarcel: "+usuarios.get(i).getVecesEnCarcel());

            }
        }
    }
}

