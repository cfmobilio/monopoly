package Tableros.Edificios;

public class Edificio {
    private String id;
    private float valor;

    public String getId() {
        return id;
    }
    public float getValor() {
        return valor;
    }

    public Edificio(String id, float valor) {
        this.id = id;
        this.valor = valor;
    }
}