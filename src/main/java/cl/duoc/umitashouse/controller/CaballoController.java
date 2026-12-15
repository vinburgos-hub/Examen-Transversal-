package cl.duoc.umitashouse.controller;

import cl.duoc.umitashouse.model.Caballo_Retirado;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;

public class CaballoController {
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
        cbTipo.getItems().addAll("PASAJEROS", "CARGA");
        vboxPasajeros.setDisable(true);
        vboxCarga.setDisable(true);
        comboBoxTipo.setOnAction(event -> {
            String tipo = comboBoxTipo.getValue();
            vboxPasajeros.setDisable(true);
            vboxCarga.setDisable(true);
            textFieldCantidadPasajeros.clear();
            checkBoxServicioPremium.setSelected(false);
            textFieldPesoCargaKg.clear();
            checkBoxCargaFragil.setSelected(false);
            if ("PASAJEROS".equals(tipo)) {
                vboxPasajeros.setDisable(false);
            } else if ("CARGA".equals(tipo)) {
                vboxCarga.setDisable(false);
            }
        });
    }

    public void cargarTablas() {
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
