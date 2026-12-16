package cl.duoc.umitashouse.controller;

import cl.duoc.umitashouse.model.Caballo_Retirado;
import cl.duoc.umitashouse.model.Caballo_Terapia;
import cl.duoc.umitashouse.model.Cuidador;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;

import java.time.LocalDate;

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
    public void initialize() {
        cbTipo.getItems().addAll("Caballo de Terapia", "Caballo de Cría", "Caballo de Retiro Pasivo");
        cbDocilidad.getItems().addAll("Alto", "Muy Alto");
        cbHoras.getItems().addAll(1, 2, 3, 4);
        cbEspecialidad.getItems().addAll("Veterinaria", "Rehabilitación", "Manejo general");
        cbTurno.getItems().addAll("Mañana", "Tarde", "Noche");

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costoMensual"));

        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colNombreCuidador.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colEspecialidad.setCellValueFactory(new PropertyValueFactory<>("especialidad"));
        colTurno.setCellValueFactory(new PropertyValueFactory<>("turno"));

        cbDocilidad.setDisable(true);
        cbHoras.setDisable(true);

        cbTipo.setOnAction(evento -> {
            String tipo = cbTipo.getValue();
            if ("Caballo de Terapia".equals(tipo)) {
                cbDocilidad.setDisable(false);
                cbHoras.setDisable(false);
            } else {
                cbDocilidad.setDisable(true);
                cbHoras.setDisable(true);
                cbDocilidad.setValue(null);
                cbHoras.setValue(null);
            }
        });

        cargarTablas();
    }

    public void cargarTablas() {
    }

    @FXML
    public void guardarCaballo(ActionEvent actionEvent) {
        try {
            if (cbTipo.getValue() == null) {
                mostrarMensaje("Debe seleccionar el tipo de caballo");
                return;
            }
            if (cbCuidador.getValue() == null) {
                mostrarMensaje("Debe seleccionar un cuidador");
                return;
            }
            if (dpIngreso.getValue() == null) {
                mostrarMensaje("Debe seleccionar la fecha de ingreso");
                return;
            }
            if (txtNombre.getText().isEmpty() || txtSalud.getText().isEmpty()) {
                mostrarMensaje("Debe ingresar el nombre y el estado de salud");
                return;
            }

            String id = txtId.getText();
            String nombre = txtNombre.getText();
            int edad = Integer.parseInt(txtEdad.getText());
            double peso = Double.parseDouble(txtPeso.getText());
            LocalDate ingreso = dpIngreso.getValue();
            String salud = txtSalud.getText();
            String tipo = cbTipo.getValue();
            Cuidador cuidador = cbCuidador.getValue();

            if (edad < 0 || peso <= 0) {
                mostrarMensaje("La edad y el peso deben ser mayores a cero");
                return;
            }
            if (repository.contarPorCuidador(cuidador.getRut()) >= 4) {
                mostrarMensaje("Ese cuidador ya tiene 4 caballos");
                return;
            }

            Caballo_Retirado c;
            if (tipo.equals("Caballo de Terapia")) {
                if (!id.startsWith("CAB-TER-") || id.length() != 12) {
                    mostrarMensaje("El ID debe ser como CAB-TER-0014");
                    return;
                }
                if (repository.contarPorTipo("TER") >= 15) {
                    mostrarMensaje("No hay cupo para caballos de terapia");
                    return;
                }
                if (cbDocilidad.getValue() == null || cbHoras.getValue() == null) {
                    mostrarMensaje("Debe ingresar la docilidad y las horas");
                    return;
                }
                c = new Caballo_Terapia(id, nombre, edad, peso, ingreso, salud,
                        cbDocilidad.getValue(), cbHoras.getValue());
            } else {
                mostrarMensaje("Los campos de este tipo aún no están en la pantalla");
                return;
            }

            c.setEstado("En cuarentena");
            c.setCuidador(cuidador);
            repository.guardar(c);
            tablaCaballos.getItems().setAll(git_purepository.listar());
            limpiarFormulario();

        } catch (NumberFormatException ex) {
            mostrarMensaje("Debe ingresar números válidos en edad y peso");
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }


    @FXML
    public void actualizarCaballo() {
        try {
            Caballo_Retirado c = tablaCaballos.getSelectionModel().getSelectedItem();
            if (c == null) {
                mostrarMensaje("Debe seleccionar un caballo de la tabla");
                return;
            }
            if (txtNombre.getText().isEmpty() || txtSalud.getText().isEmpty()) {
                mostrarMensaje("Debe ingresar el nombre y el estado de salud");
                return;
            }
            if (dpIngreso.getValue() == null) {
                mostrarMensaje("Debe seleccionar la fecha de ingreso");
                return;
            }
            if (cbCuidador.getValue() == null) {
                mostrarMensaje("Debe seleccionar un cuidador");
                return;
            }

            int edad = Integer.parseInt(txtEdad.getText());
            double peso = Double.parseDouble(txtPeso.getText());
            Cuidador cuidador = cbCuidador.getValue();

            if (edad < 0 || peso <= 0) {
                mostrarMensaje("La edad y el peso deben ser mayores a cero");
                return;
            }
            if (!cuidador.getRut().equals(c.getCuidador().getRut())
                    && repository.contarPorCuidador(cuidador.getRut()) >= 4) {
                mostrarMensaje("Ese cuidador ya tiene 4 caballos");
                return;
            }

            c.setNombre(txtNombre.getText());
            c.setEdad(edad);
            c.setPeso((int) peso);
            c.setFechaIngreso(dpIngreso.getValue());
            c.setSalud(txtSalud.getText());
            c.setCuidador(cuidador);

            repository.actualizar(c);
            cargarTablas();
            limpiarFormulario();

        } catch (NumberFormatException ex) {
            mostrarMensaje("Debe ingresar números válidos en edad y peso");
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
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

    private void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setContentText(mensaje);
        alerta.show();
    }
    private void limpiarFormulario() {
        cbTipo.setValue(null);
        cbDocilidad.setValue(null);
        cbHoras.setValue(null);
        cbCuidador.setValue(null);
        dpIngreso.setValue(null);
        txtId.clear();
        txtNombre.clear();
        txtEdad.clear();
        txtPeso.clear();
        txtSalud.clear();
    }
}