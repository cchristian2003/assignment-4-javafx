module edu.ma.westfield.javafxassignment {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.ma.westfield.javafxassignment to javafx.fxml;
    exports edu.ma.westfield.javafxassignment;
}