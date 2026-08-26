module ni.edu.uam.formulariologin {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.formulariologin to javafx.fxml;
    exports ni.edu.uam.formulariologin;
}