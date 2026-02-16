package clases;

public class Guerrero extends Personaje {
    private int fuerza;
    private String arma;
    private boolean furia;
    
    // Constructor
    public Guerrero(String nombre, int fuerza, String arma) {
        super(nombre, 250, 50 + fuerza/2, 30, "GUERRERO");
        this.fuerza = fuerza;
        this.arma = arma;
        this.furia = false;
    }
    
    @Override
    public String atacar(Personaje enemigo) {
        int danio = this.ataque + (furia ? fuerza : 0);
        String mensaje = nombre + " ataca con su " + arma + "!\n";
        mensaje += "Daño base: " + danio + "\n";
        mensaje += enemigo.recibirDanio(danio);
        
        if (furia) {
            mensaje += "\n¡FURIA ACTIVA! (+daño)";
            furia = false;
        }
        
        return mensaje;
    }
    
    @Override
    public String defender() {
        int defensaExtra = 20;
        this.defensa += defensaExtra;
        
        String mensaje = nombre + " se prepara para defender!\n";
        mensaje += "Defensa aumentada temporalmente a " + this.defensa;
        
        // Vuelve a la normalidad
        this.defensa -= defensaExtra;
        
        return mensaje;
    }
    
    @Override
    public String usarHabilidadEspecial(Personaje enemigo) {
        furia = true;
        int danio = this.ataque + this.fuerza + 10;
        
        String mensaje = "*** FURIA DE BATALLA ***\n";
        mensaje += nombre + ": Modo BERSERKER activado!\n";
        mensaje += "Golpe devastador: " + danio + " de daño!\n";
        mensaje += enemigo.recibirDanio(danio);
        
        return mensaje;
    }
    
    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + "\n" +
               "Fuerza: " + fuerza + "\n" +
               "Arma: " + arma;
    }
    
    // Getters
    public int getFuerza() {
        return fuerza;
    }
    
    public String getArma() {
        return arma;
    }
}