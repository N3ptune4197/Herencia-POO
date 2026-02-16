package clases;

public class Arquero extends Personaje {
    private int precision;
    private int flechas;
    private int velocidad;
    
    // Constructor
    public Arquero(String nombre, int precision, int velocidad) {
        super(nombre, 200, 45, 20, "ARQUERO");
        this.precision = precision;
        this.flechas = 20;
        this.velocidad = velocidad;
    }
    
    @Override
    public String atacar(Personaje enemigo) {
        if (flechas > 0) {
            flechas--;
            int danio = this.ataque + (precision / 5);
            
            String mensaje = nombre + " dispara una flecha!\n";
            mensaje += "Precisión: " + precision + "% | Velocidad: " + velocidad + "\n";
            mensaje += "Flechas restantes: " + flechas + "\n";
            
            // Probabilidad de crítico
            if (Math.random() * 100 < precision) {
                danio = (int)(danio * 1.5);
                mensaje += "¡GOLPE CRÍTICO! x1.5\n";
            }
            
            mensaje += "Daño total: " + danio + "\n";
            mensaje += enemigo.recibirDanio(danio);
            
            return mensaje;
        } else {
            String mensaje = "¡Sin flechas!\n";
            mensaje += nombre + " recarga su carcaj (+5 flechas)\n";
            flechas += 5;
            mensaje += "Flechas: " + flechas;
            
            return mensaje;
        }
    }
    
    @Override
    public String defender() {
        String mensaje = nombre + " realiza una voltereta evasiva estilo Hawkeye!\n";
        mensaje += "Velocidad: " + velocidad + "\n";
        mensaje += "¡Esquiva el próximo ataque con alta probabilidad!\n";
        mensaje += "Recarga 3 flechas";
        
        flechas += 3;
        
        return mensaje;
    }
    
    @Override
    public String usarHabilidadEspecial(Personaje enemigo) {
        if (flechas >= 3) {
            flechas -= 3;
            int danio = this.ataque + 60;
            
            String mensaje = "*** LLUVIA DE FLECHAS ***\n";
            mensaje += nombre + " dispara múltiples flechas al cielo!\n";
            mensaje += "Flechas usadas: 3 | Restantes: " + flechas + "\n";
            mensaje += "Daño acumulado: " + danio + "\n";
            mensaje += enemigo.recibirDanio(danio);
            
            return mensaje;
        } else {
            return "¡Necesitas al menos 3 flechas para esta habilidad!";
        }
    }
    
    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + "\n" +
               "Precisión: " + precision + "%\n" +
               "Flechas: " + flechas + "\n" +
               "Velocidad: " + velocidad;
    }
    
    // Getters
    public int getPrecision() {
        return precision;
    }
    
    public int getFlechas() {
        return flechas;
    }
    
    public int getVelocidad() {
        return velocidad;
    }
}