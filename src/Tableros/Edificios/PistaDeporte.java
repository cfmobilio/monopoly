package Tableros.Edificios;

import java.util.ArrayList;

public class PistaDeporte extends Edificio {

    @Override
    public float getValor() {
        return super.getValor();
    }
    public PistaDeporte(String id, float valor){
        super(id, valor);
    }

    @Override
    public String toString(){
        String r="";
        r+="\n id: " + super.getId();
        return r;
    }
}