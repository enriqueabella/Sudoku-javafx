package com.project.sudoku.model;

import javafx.scene.control.TextField;

public class Nodo {
    private int fila;
    private int columna;
    private String valor = "";
    private Nodo arriba, abajo, izquierda, derecha;
    private TextField celda; // referencia al campo visual

    public Nodo(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() { return fila; }
    public int getColumna() { return columna; }

    public String getValor() { return valor; }
    public void setValor(String valor) { this.valor = valor; }

    public Nodo getArriba() { return arriba; }
    public void setArriba(Nodo arriba) { this.arriba = arriba; }

    public Nodo getAbajo() { return abajo; }
    public void setAbajo(Nodo abajo) { this.abajo = abajo; }

    public Nodo getIzquierda() { return izquierda; }
    public void setIzquierda(Nodo izquierda) { this.izquierda = izquierda; }

    public Nodo getDerecha() { return derecha; }
    public void setDerecha(Nodo derecha) { this.derecha = derecha; }

    public TextField getCelda() { return celda; }
    public void setCelda(TextField celda) { this.celda = celda; }
}
