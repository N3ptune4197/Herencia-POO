package clases;



public abstract class Personaje {
    protected String nombre;
    protected int vida;
    protected int vidaMaxima;
    protected int ataque;
    protected int defensa;
    protected String tipo;
    
    // Constructor
    public Personaje(String nombre, int vida, int ataque, int defensa, String tipo) {
        this.nombre = nombre;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.tipo = tipo;
    }
    
    // Métodos abstractos (polimórficos)
    public abstract String atacar(Personaje enemigo);
    public abstract String defender();
    public abstract String usarHabilidadEspecial(Personaje enemigo);
    
    // Recibir daño real
    public String recibirDanio(int danio) {
        int danioReal = Math.max(1, danio - this.defensa);
        this.vida -= danioReal;
        
        if (this.vida < 0) this.vida = 0;
        
        return nombre + " recibió " + danioReal + " de daño. Vida: " + vida + "/" + vidaMaxima;
    }
    
    // nostrar información
    public String mostrarInfo() {
        return "=== " + tipo + " ===\n" +
               "Nombre: " + nombre + "\n" +
               "Vida: " + vida + "/" + vidaMaxima + "\n" +
               "Ataque: " + ataque + "\n" +
               "Defensa: " + defensa;
    }
    
    // Verificar si está vivo
    public boolean estaVivo() {
        return vida > 0;
    }
    
    // Curar vida
    public void curar(int cantidad) {
        vida += cantidad;
        if (vida > vidaMaxima) vida = vidaMaxima;
    }
    
    // Getters
    public String getNombre() {
        return nombre;
    }
    
    public int getVida() {
        return vida;
    }
    
    public int getAtaque() {
        return ataque;
    }
    
    public int getDefensa() {
        return defensa;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    // Setters
    public void setVida(int vida) {
        this.vida = vida;
    }
}