module com.project.sudoku {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;

    opens com.project.sudoku to javafx.fxml;
    exports com.project.sudoku;
}