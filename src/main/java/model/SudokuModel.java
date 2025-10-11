package com.project.sudoku.model;

import java.util.ArrayList;
import java.util.List;

public class SudokuModel {
    private Nodo inicio;
    private final int FILAS = 6;
    private final int COLUMNAS = 6;

    public SudokuModel() {
        construirNodos();
    }

    private void construirNodos() {
        Nodo[][] temp = new Nodo[FILAS][COLUMNAS];

        // Crear nodos base
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                temp[i][j] = new Nodo(i, j);
            }
        }

        // Enlazar nodos
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (i > 0) temp[i][j].setArriba(temp[i - 1][j]);
                if (i < FILAS - 1) temp[i][j].setAbajo(temp[i + 1][j]);
                if (j > 0) temp[i][j].setIzquierda(temp[i][j - 1]);
                if (j < COLUMNAS - 1) temp[i][j].setDerecha(temp[i][j + 1]);
            }
        }

        inicio = temp[0][0]; // nodo raíz
    }

    public Nodo getInicio() {
        return inicio;
    }

    // Retorna todos los nodos en una lista
    public List<Nodo> getTodosLosNodos() {
        List<Nodo> lista = new ArrayList<>();
        Nodo filaActual = inicio;

        while (filaActual != null) {
            Nodo colActual = filaActual;
            while (colActual != null) {
                lista.add(colActual);
                colActual = colActual.getDerecha();
            }
            filaActual = filaActual.getAbajo();
        }

        return lista;
    }

    // Valida las reglas del sudoku
    public boolean esValido(Nodo nodo, String valor) {
        if (valor == null || valor.isEmpty()) return true;

        int fila = nodo.getFila();
        int col = nodo.getColumna();

        // Fila
        Nodo filaInicio = inicio;
        for (int i = 0; i < fila; i++) filaInicio = filaInicio.getAbajo();
        Nodo actual = filaInicio;
        while (actual != null) {
            if (actual != nodo && valor.equals(actual.getValor())) return false;
            actual = actual.getDerecha();
        }

        // Columna
        Nodo colInicio = inicio;
        for (int i = 0; i < col; i++) colInicio = colInicio.getDerecha();
        actual = colInicio;
        while (actual != null) {
            if (actual != nodo && valor.equals(actual.getValor())) return false;
            actual = actual.getAbajo();
        }

        // Bloque 2x3
        int startRow = (fila / 2) * 2;
        int startCol = (col / 3) * 3;

        Nodo bloqueInicio = inicio;
        for (int i = 0; i < startRow; i++) bloqueInicio = bloqueInicio.getAbajo();
        for (int j = 0; j < startCol; j++) bloqueInicio = bloqueInicio.getDerecha();

        Nodo filaBloque = bloqueInicio;
        for (int i = 0; i < 2; i++) {
            Nodo celda = filaBloque;
            for (int j = 0; j < 3; j++) {
                if (celda != nodo && valor.equals(celda.getValor())) return false;
                celda = celda.getDerecha();
            }
            filaBloque = filaBloque.getAbajo();
        }

        return true;
    }
}
