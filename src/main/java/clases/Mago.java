package clases;

public class Mago extends Personaje {
    private int mana;
    private int manaMaximo;
    private String elemento;
    
    // Constructor
    public Mago(String nombre, int mana, String elemento) {
        super(nombre, 180, 40, 15, "MAGO");
        this.mana = mana;
        this.manaMaximo = mana;
        this.elemento = elemento;
    }
    
    @Override
    public String atacar(Personaje enemigo) {
        if (mana >= 15) {
            mana -= 15;
            int danio = this.ataque + 25;
            
            String mensaje = nombre + " lanza Bola de " + elemento + "!\n";
            mensaje += "Gasto de mana: 15 | Mana restante: " + mana + "/" + manaMaximo + "\n";
            mensaje += "Daño mágico: " + danio + "\n";
            mensaje += enemigo.recibirDanio(danio);
            
            return mensaje;
        } else {
            String mensaje = "¡Mana insuficiente! (" + mana + "/" + manaMaximo + ")\n";
            mensaje += nombre + " ataca con su bastón (ataque debil)\n"; // El baston hace 15 de daño
            mensaje += enemigo.recibirDanio(15);
            regenerarMana(5);
            
            return mensaje;
        }
    }
    
    @Override
    public String defender() {
        regenerarMana(25);
        
        String mensaje = nombre + " se protege con magia!\n";
        mensaje += "Escudo mágico activado\n";
        mensaje += "Regenera 25 de mana. Mana actual: " + mana + "/" + manaMaximo;
        
        return mensaje;
    }
    
    @Override
    public String usarHabilidadEspecial(Personaje enemigo) {
        if (mana >= 40) {
            mana -= 40;
            int danio = this.ataque + 70;
            
            String mensaje = "*** TORMENTA DE " + elemento.toUpperCase() + " ***\n";
            mensaje += nombre + " invoca una tormenta elemental devastadora!\n";
            mensaje += "Gasto de mana: 40 | Mana restante: " + mana + "/" + manaMaximo + "\n";
            mensaje += "Daño masivo: " + danio + "\n";
            mensaje += enemigo.recibirDanio(danio);
            
            return mensaje;
        } else {
            return "¡Mana insificiente para habilidad especial! (Se necesitan 40)";
        }
    }
    
    private void regenerarMana(int cantidad) {
        mana += cantidad;
        if (mana > manaMaximo) mana = manaMaximo;
    }
    
    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + "\n" +
               "Mana: " + mana + "/" + manaMaximo + "\n" +
               "Elemento: " + elemento;
    }
    
    // Getters
    public int getMana() {
        return mana;
    }
    
    public String getElemento() {
        return elemento;
    }
}