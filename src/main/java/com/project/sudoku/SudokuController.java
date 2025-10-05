package com.project.sudoku;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class SudokuController {

    @FXML
    private GridPane gridSudoku;

    @FXML
    private Label lblMensajes; // debe existir en tu FXML con fx:id="lblMensajes"

    @FXML
    private Label lblPosicion; // debe existir en tu FXML con fx:id="lblMensajes"

    private TextField[][] celdas = new TextField[6][6];

    @FXML
    public void initialize() {
        crearTablero();
    }

    private void crearTablero() {
        gridSudoku.getChildren().clear();
        gridSudoku.setHgap(4);
        gridSudoku.setVgap(4);
        gridSudoku.setStyle("-fx-alignment: center;");

        double cellSize = 55;
        String baseStyle = "-fx-font-size: 18px; -fx-border-color: gray; -fx-border-width: 1; -fx-background-color: white;";

        for (int fila = 0; fila < 6; fila++) {
            for (int col = 0; col < 6; col++) {
                TextField celda = new TextField();
                celda.setPrefSize(cellSize, cellSize);
                celda.setAlignment(Pos.CENTER);
                celda.setStyle(baseStyle);

                final int r = fila;
                final int c = col;

                // MOUSE enter/exit -> resaltar y mostrar posición
                celda.setOnMouseEntered(e -> {
                    // si la celda ya está marcada como error, dejamos el estilo de error
                    String current = celda.getStyle();
                    if (!current.contains("red") ) {
                        celda.setStyle(baseStyle + "-fx-background-color: lightblue;");
                    }
                    if (lblPosicion != null) lblPosicion.setText("Posición: [" + (r + 1) + ", " + (c + 1) + "]");
                });

                celda.setOnMouseExited(e -> {
                    // restaurar según si tiene error o no (recalcula todo para consistencia)
                    validarSudoku();
                    if (lblPosicion != null) lblPosicion.setText("Posición: -");
                });

                // Escuchar cambios de texto (validación en tiempo real)
                celda.textProperty().addListener((obs, oldValue, newValue) -> {
                    if (!newValue.matches("[1-6]?")) {
                        celda.setText(oldValue);
                        return;
                    }
                    validarSudoku(); // valida TODA la grilla y pinta errores
                });

                // Facilitar ingreso: al tipear 1-6 se pone el valor; backspace borra
                celda.setOnKeyTyped(ev -> {
                    String ch = ev.getCharacter();
                    if (ch.matches("[1-6]")) {
                        celda.setText(ch);
                        ev.consume();
                    } else if (ch.charAt(0) == 8) { // backspace
                        celda.clear();
                        ev.consume();
                    } else {
                        ev.consume();
                    }
                });

                celdas[fila][col] = celda;
                gridSudoku.add(celda, col, fila);
            }
        }

        // validar inicial (por si hay valores precargados)
        validarSudoku();
    }

    private void validarSudoku() {
        String baseStyle = "-fx-font-size: 18px; -fx-border-color: gray; -fx-border-width: 1; -fx-background-color: white;";
        boolean anyError = false;

        // primero restaurar estilo base a todas
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                if (celdas[i][j] != null) celdas[i][j].setStyle(baseStyle);
            }
        }

        // luego marcar errores
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                String val = celdas[i][j].getText();
                if (val == null || val.isEmpty()) continue;
                if (!esValido(i, j, val)) {
                    celdas[i][j].setStyle("-fx-font-size: 18px; -fx-border-color: red; -fx-border-width: 2; -fx-background-color: #ffcccc;");
                    anyError = true;
                }
            }
        }

        if (lblMensajes != null) {
            lblMensajes.setText(anyError ? "❌ Número repetido en fila, columna o bloque" : "");
        }
    }

    private boolean esValido(int fila, int col, String valor) {
        // fila
        for (int c = 0; c < 6; c++) {
            if (c != col && valor.equals(celdas[fila][c].getText())) return false;
        }
        // columna
        for (int r = 0; r < 6; r++) {
            if (r != fila && valor.equals(celdas[r][col].getText())) return false;
        }
        // bloque 2x3
        int startRow = (fila / 2) * 2;
        int startCol = (col / 3) * 3;
        for (int r = startRow; r < startRow + 2; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                if ((r != fila || c != col) && valor.equals(celdas[r][c].getText())) return false;
            }
        }
        return true;
    }












}
