package co.edu.poli.actividad9;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class PrimaryController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtApellido;

    @FXML
    private TextField txtEdad;

    @FXML
    private TextField txtCorreo;

    @FXML
    private ComboBox<String> cmbMarco;

    @FXML
    private TextArea txtAreaResultado;

    @FXML
    public void initialize() {
        cmbMarco.getItems().addAll(
            "Marco Negro",
            "Marco Azul",
            "Marco Verde",
            "Marco RayBan",
            "Marco Meta",
            "Marco Transparente",
            "Marco Dorado"
        );
    }

    @FXML
    private void agregar() {
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String edad = txtEdad.getText();
        String correo = txtCorreo.getText();
        String marco = cmbMarco.getValue();

        if (nombre.isEmpty() || apellido.isEmpty() || edad.isEmpty() || correo.isEmpty() || marco == null) {
            txtAreaResultado.appendText("ERROR: Por favor complete todos los campos.\n");
            return;
        }

        String resultado = "=== COTIZACION ===\n"
                + "Nombre:   " + nombre + " " + apellido + "\n"
                + "Edad:     " + edad + "\n"
                + "Correo:   " + correo + "\n"
                + "Marco:    " + marco + "\n"
                + "==================\n\n";

        txtAreaResultado.appendText(resultado);

        // Limpiar campos después de agregar
        txtNombre.clear();
        txtApellido.clear();
        txtEdad.clear();
        txtCorreo.clear();
        cmbMarco.setValue(null);
    }
}
