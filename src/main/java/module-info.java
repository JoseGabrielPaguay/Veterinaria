module co.edu.uniquindio.trabajoveterinariatrue {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens co.edu.uniquindio.trabajoveterinariatrue to javafx.fxml;
    exports co.edu.uniquindio.trabajoveterinariatrue;

    exports co.edu.uniquindio.trabajoveterinariatrue.viewController;
    opens co.edu.uniquindio.trabajoveterinariatrue.viewController to javafx.fxml;

    exports co.edu.uniquindio.trabajoveterinariatrue.controller;
    opens co.edu.uniquindio.trabajoveterinariatrue.controller to javafx.fxml;

    exports co.edu.uniquindio.trabajoveterinariatrue.model;
    opens co.edu.uniquindio.trabajoveterinariatrue.model to javafx.fxml;

}