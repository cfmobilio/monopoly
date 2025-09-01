package Tableros.Propiedades;
import Excepciones.FR.Fuera_Rango;
import Tableros.Edificios.*;
import Usuarios.Avatares.Usuario;
import Tableros.*;
import Interfaces.ConsolaNormal;
import java.util.ArrayList;

public class Solar extends Propiedad {

    private ArrayList<Casa> casas;
    private ArrayList<Hotel> hoteles;
    private ArrayList<PistaDeporte> pistaDeportes;
    private ArrayList<Piscina> piscinas;

    private float valorHotel;
    private float valorCasa;
    private float valorPiscina;
    private float valorPistaDeporte;
    private float alquilerUnaCasa;
    private float alquilerDosCasas;
    private float alquilerTresCasas;
    private float alquilerCuatroCasas;
    private float alquilerHotel;
    private float alquilerPiscina;
    private float alquilerPistaDeporte;

    public ArrayList<Casa> getCasas(){return casas;}
    public ArrayList<Hotel> getHoteles(){return hoteles;}
    public ArrayList<PistaDeporte> getPistaDeportes(){return pistaDeportes;}
    public ArrayList<Piscina> getPiscinas(){return piscinas;}
    public float getValorHotel(){return valorHotel;}
    public float getValorCasa(){return valorCasa;}
    public float getValorPiscina(){return valorPiscina;}
    public float getValorPistaDeporte(){return valorPistaDeporte;}
    public float getAlquilerUnaCasa(){return alquilerUnaCasa;}
    public float getAlquilerDosCasas(){return alquilerDosCasas;}
    public float getAlquilerTresCasas(){return alquilerTresCasas;}
    public float getAlquilerCuatroCasas(){return alquilerCuatroCasas;}
    public float getAlquilerHotel(){return alquilerHotel;}
    public float getAlquilerPiscina(){return alquilerPiscina;}
    public float getAlquilerPistaDeporte(){return alquilerPistaDeporte;}


    public Solar(String nombre, int posicion, float precio, Usuario banco, String color){
        super(nombre, posicion, valor(precio, color), (float)(valor(precio,color)*0.1), banco);
        float valor = valor(precio, color);
        super.setAlquiler((float)(valor*0.1));
        valorCasa = (float) (valor * 0.6);
        valorHotel = (float) (valor * 0.6);
        valorPiscina = (float) (valor * 0.4);
        valorPistaDeporte = (float) (valor * 1.25);
        alquilerUnaCasa = (float) (super.getAlquiler() * 5);
        alquilerDosCasas = (float) (super.getAlquiler() * 15);
        alquilerTresCasas = (float) (super.getAlquiler() * 35);
        alquilerCuatroCasas = (float) (super.getAlquiler() * 50);
        alquilerHotel = (float) (super.getAlquiler() * 70);
        alquilerPiscina = (float) (super.getAlquiler() * 25);
        alquilerPistaDeporte = (float) (super.getAlquiler() * 25);
        this.casas= new ArrayList<>();
        this.hoteles= new ArrayList<>();
        this.piscinas= new ArrayList<>();
        this.pistaDeportes= new ArrayList<>();
    }

    private static float valor(float precio, String color){
        float valor;
        if (color.equals("Negro")) {
            valor = precio / 2;
        } else if (color.equals("Cian")) {
            precio += (float) (precio * 0.3);
            valor = precio / 3;
        } else if (color.equals("Rosa")) {
            precio += (float) (precio * 0.6);
            valor = precio / 3;
        } else if (color.equals("Naranja")) {
            precio += (float) (precio * 0.9);
            valor = precio / 3;
        } else if (color.equals("Rojo")) {
            precio += (float) (precio * 1.2);
            valor = precio / 3;
        } else if (color.equals("Marron")) {
            precio += (float) (precio * 1.5);
            valor = precio / 3;
        } else if (color.equals("Verde")) {
            precio += (float) (precio * 1.8);
            valor = precio / 3;
        } else {
            precio += (float) (precio * 2.1);
            valor = precio / 2;
        }
        return valor;
    }

    public void edificar(Usuario user, Tablero tablero, String tipo) throws Fuera_Rango{
        ConsolaNormal consolaNormal = new ConsolaNormal();
        Propiedad p = (Propiedad) user.getAv().getPosicion();
        if(p.getPropietario().equals(user)){
            for (int i = 0; i < tablero.getGrupos().size(); i++){
                if(tablero.getGrupos().get(i).getPropiedades().contains(p)){
                    if(tipo.equals("casa")){
                        if (tablero.getGrupos().get(i).siConstruirCasa(user.getAv(), user.getAv().getPosicion().getNombre())){
                            tablero.getGrupos().get(i).construirCasa(user.getAv(), user.getAv().getPosicion().getNombre(),tablero.getBanco());
                        }else{
                            consolaNormal.imprimir("Por algun motivo, el usuario no puede construir la casa\n");
                        }
                    } else if (tipo.equals("hotel")) {
                        if (tablero.getGrupos().get(i).siConstruirHotel(user.getAv(), user.getAv().getPosicion().getNombre())){
                            tablero.getGrupos().get(i).construirHotel(user.getAv(), user.getAv().getPosicion().getNombre(),tablero.getBanco());
                        }else{
                            consolaNormal.imprimir("Por algun motivo, el usuario no puede construir el hotel\n");
                        }
                    } else if (tipo.equals("piscina")) {
                        if (tablero.getGrupos().get(i).siConstruirPiscnia(user.getAv(), user.getAv().getPosicion().getNombre())){
                            tablero.getGrupos().get(i).construirPiscina(user.getAv(), user.getAv().getPosicion().getNombre(),tablero.getBanco());
                        }else{
                            consolaNormal.imprimir("Por algun motivo, el usuario no puede construir la piscina\n");
                        }
                    } else if (tipo.equals("pista")) {
                        if (tablero.getGrupos().get(i).siConstruirPistaDeporte(user.getAv(), user.getAv().getPosicion().getNombre())){
                            tablero.getGrupos().get(i).construirPistaDeporte(user.getAv(), user.getAv().getPosicion().getNombre(),tablero.getBanco());
                        }else{
                            consolaNormal.imprimir("Por algun motivo, el usuario no puede construir la pista de deporte\n");
                        }
                    }else{
                        consolaNormal.imprimir("No se puede consturir un edificio del tipo especificado\n");
                    }
                }
            }
        }
    }
    public void alquiler(Usuario user, int nDados){
        float pago=0;
        ConsolaNormal consolaNormal = new ConsolaNormal();
        switch (this.casas.size()){
            case 1:
                pago+=this.alquilerUnaCasa;
                break;
            case 2:
                pago+= this.alquilerDosCasas;
                break;
            case 3:
                pago += this.alquilerTresCasas;
                break;
            case 4:
                pago += this.alquilerCuatroCasas;
                break;
        }

        pago+= this.hoteles.size()*this.alquilerHotel;
        pago+= this.piscinas.size()*this.alquilerPiscina;
        pago+= this.pistaDeportes.size()*this.alquilerPistaDeporte;

        consolaNormal.imprimir ("El pago por edificios es de "+pago);
        if(this.getGrupo().nPropiedadesGrupo(this.getPropietario())==this.getGrupo().getPropiedades().size()){
            user.transeferirDinero(user, this.getPropietario(), (this.getAlquiler()*2)+pago);
            this.setRentabilidad((this.getAlquiler()*2)+pago);
            user.setPagoAlquileres((this.getAlquiler()*2)+pago);
            this.getPropietario().setCobreAlquileres((this.getAlquiler()*2)+pago);
        }else{
            user.transeferirDinero(user, this.getPropietario(), this.getAlquiler()+pago);
            this.setRentabilidad(this.getAlquiler()+pago);
            user.setPagoAlquileres(this.getAlquiler()+pago);
            this.getPropietario().setCobreAlquileres(this.getAlquiler()+pago);
        }
    }
    @Override
    public void activarCasilla(Usuario user, int nDados, Parking p, Tablero t){
        ConsolaNormal consolaNormal = new ConsolaNormal();
        if (perteneceAOtro(user)){
            if(exento(user, this.getPropietario())){
                consolaNormal.imprimir("Queda exento de pagos por un trato\n");
            }else{
                alquiler(user, 0);
                consolaNormal.imprimir(("No queda exento\n"));
            }

        }
    }

    @Override
    public String toString() {
        String s ="Tipo: Solar\n";
        s+=super.toString();
        s+= "Numero de casas: " + this.getCasas().size() + "\n";
        s+= "Numero de hoteles: " + this.getHoteles().size() + "\n";
        s+= "Numero de piscinas: " + this.getPiscinas().size() + "\n";
        s+= "Numero de pistas de deporte: " + this.getPistaDeportes().size() + "\n";
        s+= "Alquiler de una casa " + this.alquilerUnaCasa + "\n";
        s+= "Alquiler de dos casas " + this.alquilerDosCasas + "\n";
        s+= "Alquiler de tres casas " + this.alquilerTresCasas + "\n";
        s+= "Alquiler de cuatro casas " + this.alquilerCuatroCasas + "\n";
        s+= "Alquiler de Hotel " + this.alquilerHotel + "\n";
        s+= "Alquiler de Piscina " + this.alquilerPiscina + "\n";
        s+= "Alquiler de pista de deporte " + this.alquilerPistaDeporte + "\n";
        s+= "Valor de una casa " + this.valorCasa + "\n";
        s+= "Valor de un hotel " + this.valorHotel + "\n";
        s+= "Valor de una piscina " + this.valorPiscina + "\n";
        s+= "Valor de una pista de deporte " + this.valorCasa + "\n";
        s+="\n Edificios: \n";
        s += "Casas:";
        if(this.getCasas().isEmpty()){
            s += "[";
            for (int i = 0; i< this.getCasas().size(); i++){
                s +=this.getCasas().get(i).getId();
            }
            s += "]\n";
        }else{
            s += "Ninguna\n";
        }
        s += "Hoteles:";
        if(!(this.getHoteles().isEmpty())){
            s += "[";
            for (int i = 0; i< this.getHoteles().size(); i++){
                s += this.getHoteles().get(i).getId();
            }
            s += "]\n";
        }else{
            s += "Ninguna\n";
        }
        s += "Piscinas:";
        if(!(this.getPiscinas().isEmpty())){
            s += "[";
            for (int i = 0; i< this.getPiscinas().size(); i++){
                s += this.getPiscinas().get(i).getId();
            }
            s += "]\n";
        }else{
            s += "Ninguna\n";
        }
        s += "Pistas:";
        if(!(this.getPistaDeportes().isEmpty())){
            s += "[";
            for (int i = 0; i< this.getPistaDeportes().size(); i++){
                s += this.getPistaDeportes().get(i).getId();
            }
            s += "]\n";
        }else{
            s += "Ninguna\n";
        }
        return s;
    }
}
