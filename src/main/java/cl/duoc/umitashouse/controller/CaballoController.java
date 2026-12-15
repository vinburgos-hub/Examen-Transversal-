package cl.duoc.umitashouse.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;

public class CaballoController {
    @FXML
    private ImageView imagenCaballo;
    @FXML
    private ComboBox cbTipo;
    @FXML
    private ComboBox cbDocilidad;
    @FXML
    private ComboBox cbHoras;
    @FXML
    private TextField txtId;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtEdad;
    @FXML
    private TextField txtPeso;
    @FXML
    private DatePicker dpIngreso;
    @FXML
    private TextField txtSalud;
    @FXML
    private ComboBox cbCuidador;
    @FXML
    private TableView tablaCaballos;
    @FXML
    private TableColumn colId;
    @FXML
    private TableColumn colNombre;
    @FXML
    private TableColumn colTipo;
    @FXML
    private TableColumn colCosto;
    @FXML
    private TextField txtRut;
    @FXML
    private TextField txtNombreCuidador;
    @FXML
    private TextField txtTelefono;
    @FXML
    private ComboBox cbEspecialidad;
    @FXML
    private ComboBox cbTurno;
    @FXML
    private TableView tablaCuidadores;
    @FXML
    private TableColumn colRut;
    @FXML
    private TableColumn colNombreCuidador;
    @FXML
    private TableColumn colTelefono;
    @FXML
    private TableColumn colEspecialidad;
    @FXML
    private TableColumn colTurno;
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
