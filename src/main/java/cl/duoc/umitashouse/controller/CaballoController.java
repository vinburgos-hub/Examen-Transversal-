package cl.duoc.umitashouse.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;

public class CaballoController {
    public ImageView imagenCaballo;
    public ComboBox cbTipo;
    public ComboBox cbDocilidad;
    public ComboBox cbHoras;
    public TextField txtId;
    public TextField txtNombre;
    public TextField txtEdad;
    public TextField txtPeso;
    public DatePicker dpIngreso;
    public TextField txtSalud;
    public ComboBox cbCuidador;
    public TableView tablaCaballos;
    public TableColumn colId;
    public TableColumn colNombre;
    public TableColumn colTipo;
    public TableColumn colCosto;
    public TextField txtRut;
    public TextField txtNombreCuidador;
    public TextField txtTelefono;
    public ComboBox cbEspecialidad;
    public ComboBox cbTurno;
    public TableView tablaCuidadores;
    public TableColumn colRut;
    public TableColumn colNombreCuidador;
    public TableColumn colTelefono;
    public TableColumn colEspecialidad;
    public TableColumn colTurno;
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    public void guardarCaballo(ActionEvent actionEvent) {
    }

    public void actualizarCaballo(ActionEvent actionEvent) {
    }

    public void eliminarCaballo(ActionEvent actionEvent) {
    }

    public void guardarCuidador(ActionEvent actionEvent) {
    }

    public void actualizarCuidador(ActionEvent actionEvent) {
    }

    public void eliminarCuidador(ActionEvent actionEvent) {
    }
}
