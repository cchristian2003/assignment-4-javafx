module edu.ma.westfield.javafxassignment {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;


    opens edu.ma.westfield.javafxassignment to javafx.fxml;
    exports edu.ma.westfield.javafxassignment;
}