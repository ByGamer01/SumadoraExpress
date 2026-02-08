package com.example;

import javax.swing.*;       // Importamos todos los componentes Swing (JFrame, JButton, JLabel, JTextField...)
import java.awt.*;           // Importamos herramientas de diseño (GridLayout, Color...)
import java.awt.event.ActionListener;  // Importamos la interfaz para escuchar clics de botón
import java.awt.event.ActionEvent;     // Importamos el evento que se genera al hacer clic

// La clase extiende JFrame (es una ventana) e implementa ActionListener (puede reaccionar a clics)
public class SumadoraExpress extends JFrame implements ActionListener {

    // --- ATRIBUTOS DE CLASE ---
    // Los declaramos aquí arriba para que actionPerformed() pueda acceder a ellos
    // Si los declaráramos dentro del constructor, solo existirían ahí dentro
    private JTextField campo1;      // Caja de texto para el primer número
    private JTextField campo2;      // Caja de texto para el segundo número
    private JLabel resultado;       // Etiqueta donde mostraremos el resultado
    private JButton botonSumar;     // Botón que dispara la suma

    // --- CONSTRUCTOR ---
    // Aquí montamos toda la interfaz gráfica
    public SumadoraExpress() {

        // Configuración básica de la ventana
        this.setTitle("Sumadora Express - David");   // Título de la ventana
        this.setSize(350, 200);                       // Tamaño en píxeles (ancho x alto)
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cerrar ventana = cerrar programa

        // GridLayout(filas, columnas, espacioHorizontal, espacioVertical)
        // Organiza los componentes en una cuadrícula de 4 filas y 1 columna
        // con 5 píxeles de separación entre ellos
        this.setLayout(new GridLayout(4, 1, 5, 5));

        // Creamos los componentes
        campo1 = new JTextField();          // Campo vacío para escribir el primer número
        campo2 = new JTextField();          // Campo vacío para escribir el segundo número
        botonSumar = new JButton("Sumar");  // Botón con el texto "Sumar"
        // SwingConstants.CENTER centra el texto dentro de la etiqueta
        resultado = new JLabel("Resultado: ", SwingConstants.CENTER);

        // Conectamos el ActionListener al botón
        // "this" se refiere a esta misma clase, que implementa ActionListener
        // Cuando el usuario haga clic en el botón, se ejecutará actionPerformed()
        botonSumar.addActionListener(this);

        // Añadimos los componentes a la ventana
        // El orden importa: GridLayout los coloca de arriba a abajo
        this.add(campo1);       // Fila 1: campo del primer número
        this.add(campo2);       // Fila 2: campo del segundo número
        this.add(botonSumar);   // Fila 3: botón de sumar
        this.add(resultado);    // Fila 4: etiqueta con el resultado

        // Hacemos visible la ventana (siempre al final, después de añadir todo)
        this.setVisible(true);
    }

    // --- MÉTODO actionPerformed ---
    // Este método se ejecuta AUTOMÁTICAMENTE cada vez que el usuario hace clic en el botón
    // porque el botón tiene conectado un ActionListener (this)
    @Override
    public void actionPerformed(ActionEvent evt) {
        // Usamos try-catch para controlar errores de entrada
        // Si el usuario escribe letras en vez de números, se lanzará una excepción
        try {
            // getText() obtiene el texto escrito en cada campo
            // Double.parseDouble() convierte ese texto (String) a un número decimal (double)
            // Si el texto no es un número válido, lanza NumberFormatException
            double num1 = Double.parseDouble(campo1.getText());
            double num2 = Double.parseDouble(campo2.getText());

            // Realizamos la suma
            double suma = num1 + num2;

            // Mostramos el resultado en la etiqueta
            resultado.setText("Resultado: " + suma);

        } catch (NumberFormatException e) {
            // Si el usuario ha escrito algo que no es un número (letras, símbolos...),
            // Java lanza NumberFormatException y entramos aquí
            resultado.setText("Error: introduce números válidos");
        }
    }

    // --- MÉTODO MAIN ---
    // Punto de entrada del programa: simplemente crea una instancia de la calculadora
    public static void main(String[] args) {
        new SumadoraExpress(); // Al crear el objeto, el constructor monta y muestra la ventana
    }
}