package com.project.sudoku;

import com.project.sudoku.model.Nodo;
import com.project.sudoku.model.SudokuModel;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class SudokuController {

    @FXML private GridPane gridSudoku;
    @FXML private Label lblMensajes;
    @FXML private Label lblPosicion;

    private SudokuModel modelo;

    @FXML
    public void initialize() {
        modelo = new SudokuModel();
        crearTablero();
    }

    private void crearTablero() {
        gridSudoku.getChildren().clear();
        gridSudoku.setStyle("-fx-background-color: transparent; -fx-alignment: center;");
        double cellSize = 55;

        for (Nodo nodo : modelo.getTodosLosNodos()) {
            TextField celda = new TextField();
            celda.setPrefSize(cellSize, cellSize);
            celda.setAlignment(Pos.CENTER);
            celda.getStyleClass().add("text-field");

            // guardar referencia visual en el nodo
            nodo.setCelda(celda);

            int fila = nodo.getFila();
            int col = nodo.getColumna();

            double top = (fila % 2 == 0) ? 2 : 0.5;
            double left = (col % 3 == 0) ? 2 : 0.5;
            double bottom = (fila == 5) ? 2 : 0.5;
            double right = (col == 5) ? 2 : 0.5;

            celda.setStyle(
                    "-fx-border-color: black;" +
                            "-fx-border-width: " + top + " " + right + " " + bottom + " " + left + ";" +
                            "-fx-font-size: 18px;"
            );

            // Eventos
            celda.textProperty().addListener((obs, oldValue, newValue) -> {
                if (!newValue.matches("[1-6]?")) {
                    celda.setText(oldValue);
                    return;
                }
                nodo.setValor(newValue);
                validarSudoku();
            });

            celda.setOnMouseEntered(e -> lblPosicion.setText("Posición: [" + (fila + 1) + ", " + (col + 1) + "]"));
            celda.setOnMouseExited(e -> lblPosicion.setText("Posición: -"));

            gridSudoku.add(celda, col, fila);
        }
    }

    private void validarSudoku() {
        boolean hayError = false;

        // restaurar estilos base antes de validar
        for (Nodo nodo : modelo.getTodosLosNodos()) {
            nodo.getCelda().getStyleClass().setAll("text-field");
        }

        for (Nodo nodo : modelo.getTodosLosNodos()) {
            String valor = nodo.getValor();
            if (!valor.isEmpty() && !modelo.esValido(nodo, valor)) {
                nodo.getCelda().getStyleClass().add("error");
                hayError = true;
            }
        }

        lblMensajes.setText(hayError ? "❌ Número repetido en fila, columna o bloque" : "");
    }
}
