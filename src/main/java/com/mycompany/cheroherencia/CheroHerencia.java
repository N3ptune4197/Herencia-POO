/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.cheroherencia;

import clases.Personaje;
import clases.Guerrero;
import clases.Mago;
import clases.Arquero;
import clases.ListaPersonajes;

import javax.swing.JOptionPane;

public class CheroHerencia {

    static final String[] ARMAS = {"Espada", "Hacha", "Martillo", "Lanza"}; // GUERRERO
    static final String[] ELEMENTOS = {"Fuego", "Hielo", "Rayo", "Viento"}; // MAGO

    public static void main(String[] args) {

        ListaPersonajes listaPersonajes = new ListaPersonajes();
        String opcion;

        do {
            opcion = JOptionPane.showInputDialog("**********************\n"
                    + "*    Jueguito RPG    *\n"
                    + "**********************\n\n"
                    + "1. Agregar Personaje\n"
                    + "2. Mostrar Personajes\n"
                    + "3. Jugar\n"
                    + "4. Salir\n\n"
                    + "Seleccione una opción:"
            );

            if (opcion == null) {
                break;
            }

            switch (opcion) {
                case "1" ->
                    agregarPersonaje(listaPersonajes);

                case "2" ->
                    mostrarPersonajes(listaPersonajes);

                case "3" ->
                    iniciarJuego(listaPersonajes);

                case "4" ->
                    JOptionPane.showMessageDialog(null, "Gracias por jugar!\nPrograma finalizado.");

                default ->
                    JOptionPane.showMessageDialog(null, "Opción inválida");
            }

        } while (!opcion.equals("4"));
    }

    // ========== AGREGAR PERSONAJE ==========
    static void agregarPersonaje(ListaPersonajes lista) {

        if (lista.getContador() >= 6) {
            JOptionPane.showMessageDialog(null,
                    "¡Lista llena! Máximo 6 personajes.");
            return;
        }

        String tipoOpcion = JOptionPane.showInputDialog("¿Qué tipo de personaje deseas crear?\n\n1. Guerrero\n2. Mago\n3. Arquero\n\n- Seleccione una opción:"
        );

        if (tipoOpcion == null) {
            return;
        }

        switch (tipoOpcion) {
            case "1" ->
                crearGuerrero(lista);

            case "2" ->
                crearMago(lista);

            case "3" ->
                crearArquero(lista);

            default ->
                JOptionPane.showMessageDialog(null, "Opción inválida");
        }
    }

    // Crear Guerrero
    static void crearGuerrero(ListaPersonajes lista) {
        String nombre = validarNombre(lista);
        if (nombre == null) {
            return;
        }

        int fuerza = validarAtributo("Fuerza (30-100):", 30, 100);

        String arma = validarLista(ARMAS, "Selecciona un arma:");

        Guerrero guerrero = new Guerrero(nombre, fuerza, arma);

        String resultado = lista.agregarPersonaje(guerrero);
        JOptionPane.showMessageDialog(null,
                resultado + "\n\n" + guerrero.mostrarInfo());
    }

    // Crear Mago
    static void crearMago(ListaPersonajes lista) {
        String nombre = validarNombre(lista);
        if (nombre == null) {
            return;
        }

        int mana = validarAtributo("Mana inicial (50-150):", 50, 150);

        String elemento = validarLista(ELEMENTOS, "Selecciona un elemento:");

        Mago mago = new Mago(nombre, mana, elemento);

        String resultado = lista.agregarPersonaje(mago);
        JOptionPane.showMessageDialog(null,
                resultado + "\n\n" + mago.mostrarInfo());
    }

    // Crear Arquero
    static void crearArquero(ListaPersonajes lista) {
        String nombre = validarNombre(lista);
        if (nombre == null) {
            return;
        }

        int precision = validarAtributo("Precisión (50-95):", 50, 95);
        int velocidad = validarAtributo("Velocidad (40-90):", 40, 90);

        Arquero arquero = new Arquero(nombre, precision, velocidad);

        String resultado = lista.agregarPersonaje(arquero);
        JOptionPane.showMessageDialog(null,
                resultado + "\n\n" + arquero.mostrarInfo());
    }

    // ========== MOSTRAR PERSONAJES ==========
    static void mostrarPersonajes(ListaPersonajes lista) {
        String resultado = lista.mostrarTodos();

        if (lista.getContador() > 0) {
            resultado += "\nElija un personaje para ver sus datos\n";

            String seleccion = JOptionPane.showInputDialog(resultado);

            if (seleccion != null) {
                try {
                    int indice = Integer.parseInt(seleccion) - 1;
                    Personaje p = lista.obtenerPersonaje(indice);

                    if (p != null) {
                        JOptionPane.showMessageDialog(null, p.mostrarInfo());
                    } else {
                        JOptionPane.showMessageDialog(null, "Personaje no encontrado");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Número inválido");
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, resultado);
        }
    }

    // ========== INICIAR JUEGO ==========
    static void iniciarJuego(ListaPersonajes lista) {

        if (!lista.haySuficientesParaJugar()) {
            JOptionPane.showMessageDialog(null,
                    "Se necesitan al menos 3 personajes para jugar.\n"
                    + "Personajes actuales: " + lista.getContador() + "/6");
            return;
        }

        // Seleccionar personaje del jugador
        String mensaje = lista.mostrarParaSeleccionar();
        String seleccion = JOptionPane.showInputDialog(mensaje);

        if (seleccion == null) {
            return;
        }

        
        int indice = Integer.parseInt(seleccion) - 1;
        Personaje jugador = lista.obtenerPersonaje(indice);

        if (jugador == null) {
            JOptionPane.showMessageDialog(null, "Selección inválida");
            return;
        }

        // Seleccionar aliado
        Personaje aliado = null;

        while (aliado == null) {
            int indiceAliado = (int) (Math.random() * lista.getContador());
            Personaje candidato = lista.obtenerPersonaje(indiceAliado);

            if (!candidato.getNombre().equals(jugador.getNombre())) {
                aliado = candidato;
            }
        }


        // Lista de enemigos
        Personaje[] enemigos = new Personaje[lista.getContador() - 2];
        int contadorEnemigos = 0;

        for (int i = 0; i < lista.getContador(); i++) {
            Personaje p = lista.obtenerPersonaje(i);

            if (!p.getNombre().equals(jugador.getNombre())
                    && !p.getNombre().equals(aliado.getNombre())) {
                enemigos[contadorEnemigos] = p;
                contadorEnemigos++;
            }
        }

        // Mostrar equipos
        JOptionPane.showMessageDialog(null,
                "=== EQUIPOS FORMADOS ===\n\n"
                + "TU EQUIPO:\n"
                + "• " + jugador.getNombre() + " [" + jugador.getTipo() + "]\n"
                + "• " + aliado.getNombre() + " [" + aliado.getTipo() + "] (ALIADO)\n\n"
                + "ENEMIGOS:\n"
                + obtenerListaEnemigos(enemigos, contadorEnemigos)
        );

        // Iniciar combate
        iniciarCombate(jugador, aliado, enemigos, contadorEnemigos);

    }

    // ========== SISTEMA DE COMBATE ==========
    static void iniciarCombate(Personaje jugador, Personaje aliado,
            Personaje[] enemigos, int numEnemigos) {

        int turno = 1;
        boolean combateActivo = true;

        while (combateActivo) {
            // Verificar condiciones de victoria/derrota
            if (!jugador.estaVivo() && !aliado.estaVivo()) {
                JOptionPane.showMessageDialog(null,
                        "=== DERROTA ===\n\n"
                        + "Tu equipo ha sido derrotado.\n"
                        + "¡Mejor suerte la próxima vez!");
                break;
            }

            int enemigosVivos = contarVivos(enemigos, numEnemigos);
            if (enemigosVivos == 0) {
                JOptionPane.showMessageDialog(null,
                        "=== ¡VICTORIA! ===\n\n"
                        + "¡Has derrotado a todos los enemigos!\n"
                        + "Tu equipo es el campeón.");
                break;
            }

            // ===== TURNO DEL JUGADOR =====
            if (jugador.estaVivo()) {
                String estadoCombate = obtenerEstadoCombate(jugador, aliado,
                        enemigos, numEnemigos, turno);

                String accion = JOptionPane.showInputDialog(
                        estadoCombate + "\n"
                        + "¿Qué deseas hacer?\n\n"
                        + "1. Ataque Normal\n"
                        + "2. Defender\n"
                        + "3. Habilidad Especial\n\n"
                        + "Selecciona una acción:"
                );


                Personaje enemigo = seleccionarEnemigo(enemigos, numEnemigos);
                if (enemigo == null) {
                    continue;
                }

                String resultado = "";

                switch (accion) {
                    case "1" -> resultado = jugador.atacar(enemigo);

                    case "2" -> {
                        resultado = jugador.defender();
                        jugador.curar(20);
                        resultado += "\nRecupera 20 HP";
                    }

                    case "3" -> resultado = jugador.usarHabilidadEspecial(enemigo);

                    default -> resultado = "Acción inválida. Pierdes el turno.";
                }

                JOptionPane.showMessageDialog(null,
                        "=== TU TURNO ===\n\n" + resultado);
            }

            // ===== TURNO DEL ALIADO =====
            if (aliado.estaVivo()) {
                Personaje enemigoAliado = seleccionarEnemigoAleatorio(enemigos, numEnemigos);

                if (enemigoAliado != null) {
                    int accionAliado = (int) (Math.random() * 3);
                    String resultadoAliado = "";

                    switch (accionAliado) {
                        case 0 -> resultadoAliado = aliado.atacar(enemigoAliado);
                        case 1 -> {
                            resultadoAliado = aliado.defender();
                            aliado.curar(15);
                            resultadoAliado += "\nRecupera 15 HP";
                        }
                        case 2 -> resultadoAliado = aliado.usarHabilidadEspecial(enemigoAliado);
                    }

                    JOptionPane.showMessageDialog(null,
                            "=== TURNO DE " + aliado.getNombre().toUpperCase() + " ===\n\n"
                            + resultadoAliado);
                }
            }

            // ===== TURNO DE LOS ENEMIGOS =====
            for (int i = 0; i < numEnemigos; i++) {
                if (enemigos[i].estaVivo()) {
                    // Elegir objetivo aleatorio (jugador o aliado vivos)
                    Personaje objetivo;

                    if (jugador.estaVivo() && aliado.estaVivo()) {
                        objetivo = Math.random() < 0.5 ? jugador : aliado;
                    } else if (jugador.estaVivo()) {
                        objetivo = jugador;
                    } else if (aliado.estaVivo()) {
                        objetivo = aliado;
                    } else {
                        break;
                    }

                    int accionEnemigo = (int) (Math.random() * 2); // Solo ataque o especial
                    String resultadoEnemigo = "";

                    if (accionEnemigo == 0) {
                        resultadoEnemigo = enemigos[i].atacar(objetivo);
                    } else {
                        resultadoEnemigo = enemigos[i].usarHabilidadEspecial(objetivo);
                    }

                    JOptionPane.showMessageDialog(null,
                            "=== TURNO ENEMIGO: " + enemigos[i].getNombre().toUpperCase() + " ===\n\n"
                            + resultadoEnemigo);
                }
            }

            turno++;
        }
    }

    // Seleccionar enemigo manualmente
    static Personaje seleccionarEnemigo(Personaje[] enemigos, int numEnemigos) {
        String listaEnemigos = "Selecciona tu objetivo:\n\n";
        int vivos = 0;

        for (int i = 0; i < numEnemigos; i++) {
            if (enemigos[i].estaVivo()) {
                listaEnemigos += (i + 1) + ". " + enemigos[i].getNombre()
                        + " [" + enemigos[i].getVida() + " HP]\n";
                vivos++;
            }
        }

        if (vivos == 0) {
            return null;
        }

        String seleccion = JOptionPane.showInputDialog(listaEnemigos);

        if (seleccion == null) {
            return null;
        }

        try {
            int indice = Integer.parseInt(seleccion) - 1;

            if (indice >= 0 && indice < numEnemigos && enemigos[indice].estaVivo()) {
                return enemigos[indice];
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Selección inválida");
        }

        return null;
    }

    // Seleccionar enemigo aleatorio - ALIADO
    static Personaje seleccionarEnemigoAleatorio(Personaje[] enemigos, int numEnemigos) {
        int intentos = 0;

        while (intentos < 20) {
            int indice = (int) (Math.random() * numEnemigos);

            if (enemigos[indice].estaVivo()) {
                return enemigos[indice];
            }

            intentos++;
        }

        return null;
    }

    // Contar enemigos vivos
    static int contarVivos(Personaje[] enemigos, int numEnemigos) {
        int vivos = 0;

        for (int i = 0; i < numEnemigos; i++) {
            if (enemigos[i].estaVivo()) {
                vivos++;
            }
        }

        return vivos;
    }

    // Obtener estado del combate
    static String obtenerEstadoCombate(Personaje jugador, Personaje aliado,
            Personaje[] enemigos, int numEnemigos, int turno) {
        String estado = "****************\n";
        estado += "*   TURNO " + turno + "     *\n";
        estado += "****************\n\n";

        estado += "TU PERSONAJE:\n";
        estado += "• " + jugador.getNombre() + " - " + jugador.getVida() + " HP\n\n";

        estado += "ALIADO:\n";
        estado += "• " + aliado.getNombre() + " - " + aliado.getVida() + " HP\n\n";

        estado += "ENEMIGOS VIVOS: " + contarVivos(enemigos, numEnemigos) + "\n";

        for (int i = 0; i < numEnemigos; i++) {
            if (enemigos[i].estaVivo()) {
                estado += "• " + enemigos[i].getNombre() + " - "
                        + enemigos[i].getVida() + " HP\n";
            }
        }

        return estado;
    }

    // Listya enemigos
    static String obtenerListaEnemigos(Personaje[] enemigos, int numEnemigos) {
        String lista = "";

        for (int i = 0; i < numEnemigos; i++) {
            lista += "• " + enemigos[i].getNombre() + " ["
                    + enemigos[i].getTipo() + "]\n";
        }

        return lista;
    }

    // ========== VALIDACIONES ==========
    static String validarNombre(ListaPersonajes lista) {
        String nombre;

        while (true) {
            nombre = JOptionPane.showInputDialog("Nombre del personaje (3-15 caracteres):");

            if (nombre == null) {
                return null;
            }

            if (nombre.length() < 3 || nombre.length() > 15) {
                JOptionPane.showMessageDialog(null,
                        "El nombre debe tener entre 3 y 15 caracteres");
                continue;
            }

            if (lista.buscarPorNombre(nombre) != null) {
                JOptionPane.showMessageDialog(null,
                        "Ya existe un personaje con ese nombre");
                continue;
            }

            break;
        }

        return nombre;
    }

    static int validarAtributo(String mensaje, int min, int max) {
        int valor;

        do {
            String input = JOptionPane.showInputDialog(mensaje);

            try {
                valor = Integer.parseInt(input);

                if (valor < min || valor > max) {
                    JOptionPane.showMessageDialog(null,
                            "Valor debe estar entre " + min + " y " + max);
                }
            } catch (NumberFormatException e) {
                valor = min - 1;
                JOptionPane.showMessageDialog(null, "Ingrese un número válido");
            }
        } while (valor < min || valor > max);

        return valor;
    }

    static String validarLista(String[] lista, String titulo) {
        String mensaje = titulo + "\n\n";

        for (int i = 0; i < lista.length; i++) {
            mensaje += (i + 1) + ". " + lista[i] + "\n";
        }

        int opcion;

        do {
            String input = JOptionPane.showInputDialog(mensaje);

            try {
                opcion = Integer.parseInt(input);

                if (opcion < 1 || opcion > lista.length) {
                    JOptionPane.showMessageDialog(null, "Opción inválida");
                }
            } catch (NumberFormatException e) {
                opcion = 0;
                JOptionPane.showMessageDialog(null, "Ingrese un número válido");
            }
        } while (opcion < 1 || opcion > lista.length);

        return lista[opcion - 1];
    }
}
