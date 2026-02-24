package model;

public class Criatura {
    private String nombre;
    private int fuerza;
    private int inteligencia;
    private int velocidad;

    //Genero el constructor
    public Criatura(String nombre) {
        this.nombre = nombre;
    }

    //Genero los Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int setFuerza(int fuerza) {
        this.fuerza = fuerza;
        return fuerza;
    }

    public int setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
        return inteligencia;//CUIDAO INT Y RETURN
    }

    public int setVelocidad(int velocidad) {
        this.velocidad = velocidad;
        return velocidad;
    }

    //Genero los Getters
    public int getFuerza() {
        return fuerza;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public String getNombre() {
        return nombre;
    }

    //Creo los metodos
    public String comer(){
        return " => La criatura esta comiendo";
    }

    public String descansar(){
        return " => La criatura esta descansando";
    }

    public String actualizar(){
        return toString();
    }

    public double media(){
        double resultado = 0;
        return resultado;
    }

    //Genero el toString
    @Override
    public String toString() {
        return " # Criaturas: \n" +
                " | Nombre = " + nombre + '\n' +
                " | Fuerza = " + fuerza + '\n' +
                " | Inteligencia = " + inteligencia + '\n' +
                " | Velocidad = " + velocidad + '\n';
    }
}
