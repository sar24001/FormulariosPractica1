package ni.edu.uam.formulariologin;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtContrasena;
    @FXML
    private Label lblinfo;


    @FXML
    private void mostrarDatos(){
        String nombre= txtNombre.getText();
        String usuario= txtUsuario.getText();
        String password = txtContrasena.getText();

        lblinfo.setText("Nombre: "+nombre + "\nUsuario: "+usuario+ "\nPassword: "+password);
    }
}
