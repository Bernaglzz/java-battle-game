package model;

public class Orco extends Criatura {
    private int destreza;

    //Genero el constructor
    public Orco(String nombre) {
        super(nombre);
        int inteligencia = setInteligencia((int) (Math.random()*3) +1);
        int velocidad = setVelocidad((int) (Math.random()*3) +1);
        int fuerza = setFuerza((int) (Math.random()*4) +7);
        int destreza = setDestreza((int) (Math.random()*10)+1);
    }

    //Genero Setters
    public int setDestreza(int destreza) {
        this.destreza = destreza;
        return destreza;
    }

    //Genero Getters
    public int getDestreza() {
        return destreza;
    }

    //Genero metodos de sobrescritura
    @Override
    public String comer(){
        setDestreza((getDestreza()+1));
        setFuerza((int) (getFuerza()*0.15)+getFuerza());
        return " => El Orco esta comiendo";
    }

    @Override
    public String descansar(){
        setDestreza((int) ((getDestreza()*0.05) + getDestreza()));
        setInteligencia((getInteligencia()-1));
        return " => El Orco esta descansando";
    }

    @Override
    public String actualizar(){
        destreza +=1;
        return toString();
    }

    public double media(){
        double resultado;
        resultado = (getDestreza()+getFuerza()+getInteligencia()+getVelocidad())/4;
        return resultado;
    }

    //Genero el toString
    @Override
    public String toString() {
        return super.toString() + "-> # Orco: \n" +
                " | Destreza = " + destreza + '\n';
    }


}
