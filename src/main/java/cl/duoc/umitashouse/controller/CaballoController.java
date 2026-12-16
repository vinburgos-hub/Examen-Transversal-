package cl.duoc.umitashouse.controller;

import cl.duoc.umitashouse.model.*;
import cl.duoc.umitashouse.repository.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.sql.SQLException;
import java.time.LocalDate;

public class CaballoController {
    @FXML private Label mensaje;
    @FXML private TextField txtId, txtNombre, txtEdad, txtPeso, txtSalud;
    @FXML private DatePicker dpIngreso;
    @FXML private ComboBox<String> cbTipo, cbEstado, cbDocilidad, cbPedigri, cbMovilidad;
    @FXML private ComboBox<Integer> cbHoras, cbCrias;
    @FXML private CheckBox chkMedicacion;
    @FXML private VBox terapia, cria, pasivo;
    @FXML private ComboBox<Cuidador> cbCuidador;
    @FXML private TableView<Caballo_Retirado> tablaCaballos;
    @FXML private TableColumn<Caballo_Retirado, String> colId, colNombre, colTipo;
    @FXML private TableColumn<Caballo_Retirado, Cuidador> colCuidador;
    @FXML private TableColumn<Caballo_Retirado, Double> colCosto;

    @FXML private TextField txtRut, txtNombreCuidador, txtTelefono;
    @FXML private ComboBox<String> cbEspecialidad, cbTurno;
    @FXML private TableView<Cuidador> tablaCuidadores;
    @FXML private TableColumn<Cuidador, String> colRut, colNombreCuidador, colTelefono, colEspecialidad, colTurno;

    private final CuidadorRepository cuidadores = new CuidadorRepository();
    private final CaballoRepository caballos = new CaballoRepository();

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("Terapia", "Cría", "Retiro pasivo");
        cbEstado.getItems().addAll("En cuarentena", "Activo en el establo", "En tratamiento", "Dado de baja");
        cbDocilidad.getItems().addAll("Alto", "Muy Alto");
        cbHoras.getItems().addAll(1, 2, 3, 4);
        cbPedigri.getItems().addAll("Grado 1", "Grado 2", "Nacional");
        for (int i = 0; i <= 15; i++) {
            cbCrias.getItems().add(i);
        }
        cbMovilidad.getItems().addAll("Normal", "Asistida", "Reducida");
        cbEspecialidad.getItems().addAll("Veterinaria", "Rehabilitación", "Manejo general");
        cbTurno.getItems().addAll("Mañana", "Tarde", "Noche");

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colCuidador.setCellValueFactory(new PropertyValueFactory<>("cuidador"));
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costoMensual"));
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colNombreCuidador.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colEspecialidad.setCellValueFactory(new PropertyValueFactory<>("especialidad"));
        colTurno.setCellValueFactory(new PropertyValueFactory<>("turno"));

        cbTipo.valueProperty().addListener((obs, anterior, actual) -> mostrarCampos());
        mostrarCampos();
        cbEstado.setValue("En cuarentena");
        cbEstado.setDisable(true);
        tablaCuidadores.getSelectionModel().selectedItemProperty().addListener((obs, antes, actual) -> {
            if (actual != null) {
                mostrarCuidador(actual);
            } else {
                limpiarCuidador();
            }
        });
        tablaCaballos.getSelectionModel().selectedItemProperty().addListener((obs, antes, actual) -> {
            if (actual != null) {
                mostrarCaballo(actual);
            } else {
                limpiarCaballo();
            }
        });
        cargarTablas();
    }

    private void mostrarCampos() {
        String tipo = cbTipo.getValue();
        terapia.setVisible("Terapia".equals(tipo));
        cria.setVisible("Cría".equals(tipo));
        pasivo.setVisible("Retiro pasivo".equals(tipo));
        terapia.setManaged(terapia.isVisible());
        cria.setManaged(cria.isVisible());
        pasivo.setManaged(pasivo.isVisible());
        if (terapia.isVisible()) {
            txtId.setPromptText("Código CAB-TER-0001");
        } else if (cria.isVisible()) {
            txtId.setPromptText("Código CAB-CRI-0001");
        } else if (pasivo.isVisible()) {
            txtId.setPromptText("Código CAB-PAS-0001");
        } else {
            txtId.setPromptText("Código del caballo");
        }
    }

    private void cargarTablas() {
        try {
            tablaCuidadores.getItems().setAll(cuidadores.listar());
            cbCuidador.getItems().setAll(tablaCuidadores.getItems());
            tablaCaballos.getItems().setAll(caballos.listar());
        } catch (SQLException ex) {
            mensaje.setText("No se pudo cargar la base. Revisa la conexión y el SQL. " + ex.getMessage());
        }
    }

    private void mostrarCuidador(Cuidador c) {
        txtRut.setText(c.getRut());
        txtRut.setEditable(false);
        txtNombreCuidador.setText(c.getNombre());
        txtTelefono.setText(c.getTelefono());
        cbEspecialidad.setValue(c.getEspecialidad());
        cbTurno.setValue(c.getTurno());
    }

    @FXML
    private void limpiarCuidador() {
        tablaCuidadores.getSelectionModel().clearSelection();
        txtRut.setEditable(true);
        txtRut.clear();
        txtNombreCuidador.clear();
        txtTelefono.clear();
        cbEspecialidad.setValue(null);
        cbTurno.setValue(null);
    }

    private Cuidador leerCuidador() {
        String rut = txtRut.getText().trim().toUpperCase();
        String nombre = txtNombreCuidador.getText().trim();
        String telefono = txtTelefono.getText().trim();
        if (rut.isBlank() || nombre.isBlank() || telefono.isBlank()
                || cbEspecialidad.getValue() == null || cbTurno.getValue() == null) {
            throw new IllegalArgumentException("Completa todos los datos del cuidador.");
        }
        if (rut.length() > 15 || nombre.length() > 100 || telefono.length() > 20) {
            throw new IllegalArgumentException("Máximos permitidos de RUT, nombre y teléfono: 15, 100 y 20 caracteres.");
        }
        return new Cuidador(rut, nombre, telefono, cbEspecialidad.getValue(), cbTurno.getValue());
    }

    @FXML
    private void guardarCuidador() {
        if (!txtRut.isEditable()) {
            mensaje.setText("Usa Actualizar o limpia la ficha para ingresar otro cuidador.");
            return;
        }
        try {
            boolean guardado = cuidadores.guardar(leerCuidador());
            terminarCuidador(guardado, "Cuidador registrado.");
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    @FXML
    private void actualizarCuidador() {
        if (tablaCuidadores.getSelectionModel().getSelectedItem() == null) {
            mensaje.setText("Selecciona un cuidador de la tabla.");
            return;
        }
        try {
            boolean actualizado = cuidadores.actualizar(leerCuidador());
            terminarCuidador(actualizado, "Cuidador actualizado.");
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    @FXML
    private void eliminarCuidador() {
        Cuidador c = tablaCuidadores.getSelectionModel().getSelectedItem();
        if (c == null) {
            mensaje.setText("Selecciona un cuidador de la tabla.");
            return;
        }
        try {
            if (cuidadores.contarCaballos(c.getRut()) > 0) {
                mensaje.setText("Reasigna los caballos antes de eliminar al cuidador.");
                return;
            }
            if (confirmar(c.toString())) {
                terminarCuidador(cuidadores.eliminar(c.getRut()), "Cuidador eliminado.");
            }
        } catch (SQLException ex) {
            mostrarError(ex);
        }
    }

    private void terminarCuidador(boolean cambio, String texto) {
        mensaje.setText(cambio ? texto : "No se encontró el cuidador.");
        limpiarCuidador();
        cbCuidador.setValue(null);
        if (tablaCaballos.getSelectionModel().getSelectedItem() != null) {
            limpiarCaballo();
        }
        cargarTablas();
    }

    private boolean confirmar(String ficha) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "¿Eliminar a " + ficha + "?");
        alerta.setHeaderText("Eliminar ficha");
        return alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    private void mostrarError(Exception ex) {
        if (ex instanceof SQLException sql && (sql.getErrorCode() == 1062 || "23505".equals(sql.getSQLState()))) {
            mensaje.setText("Ya existe una ficha con ese RUT o código.");
        } else if (ex instanceof NumberFormatException) {
            mensaje.setText("Revisa los números de edad y peso.");
        } else {
            mensaje.setText(ex.getMessage());
        }
    }

    private void mostrarCaballo(Caballo_Retirado c) {
        txtId.setText(c.getId());
        txtId.setEditable(false);
        cbTipo.setDisable(true);
        txtNombre.setText(c.getNombre());
        txtEdad.setText(String.valueOf(c.getEdad()));
        txtPeso.setText(String.valueOf(c.getPeso()));
        dpIngreso.setValue(c.getFecha_ingreso());
        txtSalud.setText(c.getEstado_salud());
        cbEstado.setDisable(false);
        cbEstado.setValue(c.getEstado());
        cbCuidador.setValue(null);
        if (c.getCuidador() != null) {
            for (Cuidador cuidador : cbCuidador.getItems()) {
                if (cuidador.getRut().equals(c.getCuidador().getRut())) {
                    cbCuidador.setValue(cuidador);
                    break;
                }
            }
        }

        if (c instanceof Caballo_Terapia t) {
            cbTipo.setValue("Terapia");
            cbDocilidad.setValue(t.getNivel_docilidad());
            cbHoras.setValue(t.getHoras_max_ses_diaria());
        } else if (c instanceof Caballo_Cria cria) {
            cbTipo.setValue("Cría");
            cbPedigri.setValue(cria.getPedigriCertificado());
            cbCrias.setValue(cria.getNumeroCriasRegistradas());
        } else if (c instanceof Caballo_Retiro_Pasivo p) {
            cbTipo.setValue("Retiro pasivo");
            cbMovilidad.setValue(p.getNivelMovilidad());
            chkMedicacion.setSelected(p.isRequiereMedicacion());
        }
    }

    @FXML
    private void limpiarCaballo() {
        tablaCaballos.getSelectionModel().clearSelection();
        txtId.setEditable(true);
        txtId.clear();
        txtNombre.clear();
        txtEdad.clear();
        txtPeso.clear();
        dpIngreso.setValue(null);
        txtSalud.clear();
        cbEstado.setValue("En cuarentena");
        cbEstado.setDisable(true);
        cbCuidador.setValue(null);
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        cbDocilidad.setValue(null);
        cbHoras.setValue(null);
        cbPedigri.setValue(null);
        cbCrias.setValue(null);
        cbMovilidad.setValue(null);
        chkMedicacion.setSelected(false);
    }

    private Caballo_Retirado leerCaballo() {
        String tipo = cbTipo.getValue();
        String codigo = txtId.getText().trim().toUpperCase();
        String nombre = txtNombre.getText().trim();
        String salud = txtSalud.getText().trim();
        LocalDate fecha = dpIngreso.getValue();
        if (tipo == null || fecha == null || cbCuidador.getValue() == null || cbEstado.getValue() == null) {
            throw new IllegalArgumentException("Selecciona tipo, fecha, cuidador y estado del establo.");
        }
        if (nombre.isBlank() || salud.isBlank() || nombre.length() > 100 || salud.length() > 100) {
            throw new IllegalArgumentException("Escribe nombre y salud con un máximo de 100 caracteres cada uno.");
        }
        int edad = Integer.parseInt(txtEdad.getText().trim());
        String kilos = txtPeso.getText().trim().replace(',', '.');
        if (edad < 0 || !kilos.matches("[0-9]{1,4}([.][0-9]{1,2})?") || Double.parseDouble(kilos) <= 0) {
            throw new IllegalArgumentException("Edad desde 0 y peso entre 0,01 y 9999,99 kg, con hasta dos decimales.");
        }
        double peso = Double.parseDouble(kilos);
        Caballo_Retirado caballo;
        if ("Terapia".equals(tipo)) {
            validarCodigo(codigo, "TER");
            if (cbDocilidad.getValue() == null || cbHoras.getValue() == null) {
                throw new IllegalArgumentException("Selecciona docilidad y horas de terapia.");
            }
            caballo = new Caballo_Terapia(codigo, nombre, edad, peso, fecha, salud,
                    cbDocilidad.getValue(), cbHoras.getValue());
        } else if ("Cría".equals(tipo)) {
            validarCodigo(codigo, "CRI");
            if (cbPedigri.getValue() == null || cbCrias.getValue() == null) {
                throw new IllegalArgumentException("Selecciona pedigrí y número de crías.");
            }
            caballo = new Caballo_Cria(codigo, nombre, edad, peso, fecha, salud,
                    cbPedigri.getValue(), cbCrias.getValue());
        } else {
            validarCodigo(codigo, "PAS");
            if (cbMovilidad.getValue() == null) {
                throw new IllegalArgumentException("Selecciona el nivel de movilidad.");
            }
            caballo = new Caballo_Retiro_Pasivo(codigo, nombre, edad, peso, fecha, salud,
                    cbMovilidad.getValue(), chkMedicacion.isSelected());
        }
        caballo.setCuidador(cbCuidador.getValue());
        caballo.setEstado(cbEstado.getValue());
        return caballo;
    }

    private void validarCodigo(String codigo, String prefijo) {
        if (!codigo.matches("CAB-" + prefijo + "-[0-9]{4}")) {
            throw new IllegalArgumentException("Usa un código como CAB-" + prefijo + "-0001.");
        }
    }

    private void validarCupo(Cuidador cuidador) throws SQLException {
        if (cuidadores.contarCaballos(cuidador.getRut()) >= Cuidador.MAX_CABALLOS) {
            throw new IllegalArgumentException("Este cuidador ya tiene cuatro caballos. Elige otro.");
        }
    }

    @FXML
    private void guardarCaballo() {
        if (!txtId.isEditable()) {
            mensaje.setText("Usa Actualizar o limpia la ficha para ingresar otro caballo.");
            return;
        }
        try {
            Caballo_Retirado caballo = leerCaballo();
            validarCupo(caballo.getCuidador());
            if (caballo instanceof Caballo_Terapia && caballos.contarTerapia() >= 15) {
                mensaje.setText("Ya hay 15 caballos de terapia.");
                return;
            }
            terminarCaballo(caballos.guardar(caballo), "Caballo registrado en cuarentena.");
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    @FXML
    private void actualizarCaballo() {
        Caballo_Retirado anterior = tablaCaballos.getSelectionModel().getSelectedItem();
        if (anterior == null) {
            mensaje.setText("Selecciona un caballo de la tabla.");
            return;
        }
        try {
            Caballo_Retirado nuevo = leerCaballo();
            if (anterior.getCuidador() == null ||
                    !anterior.getCuidador().getRut().equals(nuevo.getCuidador().getRut())) {
                validarCupo(nuevo.getCuidador());
            }
            terminarCaballo(caballos.actualizar(nuevo), "Ficha del caballo actualizada.");
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    @FXML
    private void eliminarCaballo() {
        Caballo_Retirado c = tablaCaballos.getSelectionModel().getSelectedItem();
        if (c == null) {
            mensaje.setText("Selecciona un caballo de la tabla.");
            return;
        }
        try {
            if (confirmar(c.getNombre() + " (" + c.getId() + ")")) {
                terminarCaballo(caballos.eliminar(c.getId()), "Caballo eliminado.");
            }
        } catch (SQLException ex) {
            mostrarError(ex);
        }
    }

    private void terminarCaballo(boolean cambio, String texto) throws SQLException {
        mensaje.setText(cambio ? texto : "No se encontró el caballo.");
        limpiarCaballo();
        tablaCaballos.getItems().setAll(caballos.listar());
    }
}
