package co.edu.uniquindio.fx10.controllers;

import co.edu.uniquindio.fx10.App;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class DashboardController {

    @FXML
    private VBox contenedorPrincipal;

    @FXML
    public void initialize() {
        cargarVistaListado();
    }

    private void cargarVistaListado() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/co/edu/uniquindio/fx10/vista/ListadoProducto.fxml"));
            Parent listado = loader.load();

            // Pasar referencia del DashboardController al ListadoProductoController
            ListadoProductoController controller = loader.getController();
            controller.setDashboardController(this);

            contenedorPrincipal.getChildren().clear();
            contenedorPrincipal.getChildren().add(listado);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public VBox getContenedorPrincipal() {
        return contenedorPrincipal;
    }
}
