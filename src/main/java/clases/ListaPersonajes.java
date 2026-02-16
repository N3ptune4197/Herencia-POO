package clases;

public class ListaPersonajes {
    private Personaje[] personajes;
    private int contador;
    
    // Constructor
    public ListaPersonajes() {
        this.personajes = new Personaje[6];
        this.contador = 0;
    }
    
    // Agregar personaje
    public String agregarPersonaje(Personaje personaje) {
        if (contador >= personajes.length) {
            return "Error: Lista llena. Máximo 6 personajes.";
        }
        
        // Verificar que no exista el nombre
        if (buscarPorNombre(personaje.getNombre()) != null) {
            return "Error: Ya existe un personaje con ese nombre.";
        }
        
        personajes[contador] = personaje;
        contador++;
        
        return "Personaje '" + personaje.getNombre() + "' agregado exitosamente!";
    }
    
    // Buscar personaje por nombre
    public Personaje buscarPorNombre(String nombre) {
        for (int i = 0; i < contador; i++) {
            if (personajes[i].getNombre().equalsIgnoreCase(nombre)) {
                return personajes[i];
            }
        }
        return null;
    }
    
    // Obtener personaje por índice
    public Personaje obtenerPersonaje(int indice) {
        if (indice >= 0 && indice < contador) {
            return personajes[indice];
        }
        return null;
    }
    
    // Mostrar todos los personajes
    public String mostrarTodos() {
        if (contador == 0) {
            return "No hay personajes registrados.";
        }
        
        String mensaje = "=== LISTA DE PERSONAJES (" + contador + "/6) ===\n\n";
        
        for (int i = 0; i < contador; i++) {
            mensaje += (i + 1) + ". " + personajes[i].getNombre() + 
                         " [" + personajes[i].getTipo() + "]\n";
            mensaje += "   Vida: " + personajes[i].getVida() + "/" + 
                         personajes[i].vidaMaxima + " | Ataque: " + 
                         personajes[i].getAtaque() + "\n\n";
        }
        
        return mensaje;
    }
    
    // Mostrar personajes para seleccionar
    public String mostrarParaSeleccionar() {
        if (contador == 0) {
            return null;
        }
        
        String resultado = "Selecciona tu personaje:\n\n";
        
        for (int i = 0; i < contador; i++) {
            resultado += (i + 1) + ". " + personajes[i].getNombre() + " [" + personajes[i].getTipo() + "]\n";
        }
        
        return resultado;
    }
    
    // >3 PARA JUGAR ////         1. EL PERSONAJE QUE JUEGAS, 2. EL ALIADO 3. EL ENEMIGO, MINIMO 3 PARA JUGAR
    public boolean haySuficientesParaJugar() {
        return contador >= 3;
    }
    
    // Getters
    public Personaje[] getPersonajes() {
        return personajes;
    }
    
    public int getContador() {
        return contador;
    }
}