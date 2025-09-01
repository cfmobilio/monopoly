package Interfaces;

import Excepciones.AI.E_Trato;
import Excepciones.AI.E_Usuario;
import Excepciones.AI.Propiedad.E_Propiedad;
import Excepciones.FR.Dinero;
import Tableros.Tablero;
import Usuarios.Avatares.Usuario;

//En esta interfaz, tendremos un conjunto de métodos que se corresponderán a los
//que introduce el usuario por linea de comandos. Juego va a tener que impelmentar esta interfaz
public interface Comando {
    public void proponerTrato(Usuario origen, String Usuario, String propiedad1, float cantidad_dar, String propiedad2, float cantidad_recibir, String propiedad3, int nTurnos, int comandos) throws E_Propiedad, E_Usuario, Dinero;
    public void aceptarTrato(Usuario user, String id) throws E_Propiedad, E_Usuario, E_Trato, Dinero;
    public void lanzardados_avanzado(Usuario usuario, Tablero tablero);
    public void lanzardados(Usuario usuario, Tablero tablero);
    public void jugador(Usuario usuario);
    public void ljugadores();
    public void lavatares();
    public void comprarpropiedad(Usuario user, Usuario banca, String nombre);
    public void compraredificio(Usuario user, Usuario banca, String tipo);
    public void venderedificio(Usuario user, Usuario banca, String tipo, String propiedad,int cantidad);
    public void dcasilla(String nom_casilla);
    public void djugador(String nom_jugador);
    public void davatar(char nom_avatar);
    public void edificios(Tablero tablero);
    public void edificiosgrupo(Tablero tablero, String color);
    public void enventa(Usuario banca);
    public void vertablero();
    public void incrementarPrecio();
    public void cambiarmodo(Usuario usuario);
    public void estadisticas_jugador(String nombre);


    }
