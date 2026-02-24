package model;

public class Jugador {
    private String nombreUsu;
    private String password;
    private String correo;

    //Genero el constructor
    public Jugador(String nombreUsu, String password, String correo) {
        this.nombreUsu = nombreUsu;
        this.password = password;
        this.correo = correo;
    }

    //Genero Setters
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setNombreUsu(String nombreUsu) {
        this.nombreUsu = nombreUsu;
    }

    //Genero Getters
    public String getNombreUsu() {
        return nombreUsu;
    }

    public String getPassword() {
        return password;
    }

    public String getCorreo() {
        return correo;
    }

    //Genero toString

    @Override
    public String toString() {
        return " # Jugadores: \n" +
                " | Nombre de Usuario = " + nombreUsu + "\n" +
                " | Contraseña = " + password + "\n" +
                " | Correo Electronico = " + correo + '\n';
    }
}
