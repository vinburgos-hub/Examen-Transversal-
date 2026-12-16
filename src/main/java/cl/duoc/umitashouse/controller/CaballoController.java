package cl.duoc.umitashouse.controller;

import cl.duoc.umitashouse.model.Caballo_Retirado;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;

public class CaballoController {

    public Label mensaje;
    @FXML
    private ImageView imagenCaballo;
    @FXML
    private ComboBox<String> cbTipo;
    @FXML
    private ComboBox<String> cbDocilidad;
    @FXML
    private ComboBox<Integer> cbHoras;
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
    private ComboBox<Cuidador> cbCuidador;
    @FXML
    private TableView<Caballo_Retirado> tablaCaballos;
    @FXML
    private TableColumn<Caballo_Retirado,String> colId;
    @FXML
    private TableColumn<Caballo_Retirado,Integer> colNombre;
    @FXML
    private TableColumn<Caballo_Retirado, String> colTipo;
    @FXML
    private TableColumn<Caballo_Retirado,Integer> colCosto;
    @FXML
    private TextField txtRut;
    @FXML
    private TextField txtNombreCuidador;
    @FXML
    private TextField txtTelefono;
    @FXML
    private ComboBox<String> cbEspecialidad;
    @FXML
    private ComboBox<String> cbTurno;
    @FXML
    private TableView<Cuidador> tablaCuidadores;
    @FXML
    private TableColumn<Cuidador, String> colRut;
    @FXML
    private TableColumn<Cuidador, String> colNombreCuidador;
    @FXML
    private TableColumn<Cuidador, String> colTelefono;
    @FXML
    private TableColumn<Cuidador, String> colEspecialidad;
    @FXML
    private TableColumn<Cuidador, String> colTurno;

    @FXML
    public void initialize(){
        cargarTablas();
        cbTipo.getItems().addAll("Cria", "Retiro Pasivo, Terapia");
        cbTipo.getItems().addAll("Cria", "Retiro Pasivo, Terapia");

    }

    public void cargarTablas() {
    }

    @FXML
    public void guardarCaballo(ActionEvent actionEvent) {
        try {

            String tipo = cbTipo.getValue();
            if (tipo == null) {
                mostrarmensaje("Selecciona el tipo de caballo.");
                return;
            }
            String prefijo = switch (tipo) {
                case "Caballo de Terapia" -> "TER";
                case "Caballo de Cría" -> "CRI";
                default -> "PAS";
            }
        } catch (Exception ex) {
            mostrarmensaje("Selecciona el tipo de caballo.");
        }
    }

    @FXML
    public void actualizarCaballo() {
    }

    @FXML
    public void eliminarCaballo() {
    }

    @FXML
    public void guardarCuidador() {
    }

    @FXML
    public void actualizarCuidador() {
    }

    @FXML
    public void eliminarCuidador() {
    }
}