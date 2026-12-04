package org.example.vetluna;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.net.URL;
import javafx.util.StringConverter;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Window;

public class VeterinariaController {
    @FXML
    private ResourceBundle resources;
    @FXML
    private URL location;

    //Panel Principal

    @FXML
    private TableColumn<?, ?> colEstado;
    @FXML
    private TableColumn<?, ?> colHora;
    @FXML
    private TableColumn<?, ?> colMascota;
    @FXML
    private TableColumn<?, ?> colMedico;
    @FXML
    private TableView<Cliente> tblListaDeClientes;
    @FXML
    private TableColumn<?, ?> ColServicio;

    //Clientes

    @FXML
    private TableColumn<?, ?> colIdClientes;
    @FXML
    private TableColumn<?, ?> colNombreClientes;
    @FXML
    private TableColumn<?, ?> colTelefonoClientes;
    @FXML
    private TableView<?> tblProximasCitas;
    @FXML
    private TextField textFieldBuscarIdoNombreCliente;
    @FXML
    private TextField textFieldIdCliente;
    @FXML
    private TextField textFieldNombreCliente;
    @FXML
    private TextField textFieldTelefonoCliente;
    @FXML
    private Button btnGuardarCambiosNuevoCliente;
    @FXML
    private Button btnMostrarClientes;
    @FXML
    private Button btnNuevoCliente;
    @FXML
    private Button bttnBuscarCliente;
    @FXML
    private Button btnEliminarCliente;

    //Mascotas

    @FXML
    private Button btnBuscarMascota;
    @FXML
    private Button btnGuardarCambiosMascota;
    @FXML
    private Button btnMostrarTodoMascota;
    @FXML
    private Button btnNuevaMascota;
    @FXML
    private ComboBox<String> cmbEspecieMascota;
    @FXML
    private ComboBox<Cliente> cmdPropietarioMascota;
    @FXML
    private TableColumn<Mascota, Integer> colIdListaMascota;
    @FXML
    private TableColumn<Mascota, String> colNombreListaMascotas;
    @FXML
    private TableColumn<Mascota, String> colEspecieListaMascotas;
    @FXML
    private TableColumn<Mascota, String> colPropietarioListaMascotas;
    @FXML
    private TableView<Mascota> tblListaMascotas;
    @FXML
    private TextField textFieldMascotasId;
    @FXML
    private TextField textFieldMascotasNombre;
    @FXML
    private TextField txtBuscarIdNombreMascota;
    @FXML
    private TextField txtEdadMascota;
    @FXML
    private TextField txtrazaMascota;
    @FXML
    private TextField txtPesoMascota;
    @FXML
    private Button btnEliminarMascota;

    //Agendar cita

    @FXML
    private Button btnConsultarCitasAgendarCita;
    @FXML
    private Button btnGuardarCitaAagendarCita;
    @FXML
    private Button btnNuevaCitaAgendarCita;
    @FXML
    private ComboBox<?> cmbEstadoAgendarCita;
    @FXML
    private ComboBox<?> cmbHoraAgendarCita;
    @FXML
    private ComboBox<?> cmbServicioAgendarCita;
    @FXML
    private ComboBox<?> cmdMascotaAgendarCita;
    @FXML
    private ComboBox<?> cmdMedicoAgendarCita;
    @FXML
    private TableColumn<?, ?> colEstadoAgendarCita;
    @FXML
    private TableColumn<?, ?> colHoraAgendarCita;
    @FXML
    private TableColumn<?, ?> colMascotaAgendarCita;
    @FXML
    private TableColumn<?, ?> colMedicoAgendarCita;
    @FXML
    private TableColumn<?, ?> colServicioAgendarCita;
    @FXML
    private DatePicker drpFechaAgendarCita;
    @FXML
    private DatePicker dtpFechaConsultarAgendarCita;
    @FXML
    private TableView<?> tblListadeProximasCitasAgendrCitas;
    @FXML
    private TextField txtMotivoAgendarCita;

    //Expediente Clinico

    @FXML
    private Button btnBuscarExpediente;
    @FXML
    private Button btnGuardarConsultaExpediente;
    @FXML
    private Button btnGuardarSeguimiento;
    @FXML
    private Button btnGuardarVacunas;
    @FXML
    private TableView<?> tblHistorialAtenciones;
    @FXML
    private ComboBox<?> cmbCitaExpedienteMedico;
    @FXML
    private ComboBox<?> cmbMascotaExpediente;
    @FXML
    private ComboBox<?> cmbMedicoExpediente;
    @FXML
    private TableColumn<?, ?> colServicioHistorialAtenciones;
    @FXML
    private TableColumn<?, ?> colFechaHistorialAtenciones;
    @FXML
    private TextField txtClienteIdoNombreExpedienteBusqueda;
    @FXML
    private TextField txtConsultaDiagnostico;
    @FXML
    private TableColumn<?, ?> colMedicoHistorialAtenciones;
    @FXML
    private TextField txtConsultaMotivo;
    @FXML
    private TextField txtConsultaObervaciones;
    @FXML
    private TextField txtConsultaTratamiento;
    @FXML
    private DatePicker txtFechaExpedienteMedico;
    @FXML
    private TextField txtObservacionesSeguimiento;
    @FXML
    private TextField txtSeguimientoDiagnostico;
    @FXML
    private TextField txtSeguimientoMotivo;
    @FXML
    private TextField txtSeguimientoTratamiento;
    @FXML
    private TextField txtVacunasDiagnostico;
    @FXML
    private TextField txtVacunasMotivo;
    @FXML
    private TextField txtVacunasObservaciones;
    @FXML
    private TextField txtVacunasTratamiento;

    //Pagos

    @FXML
    private Button btnConsultarPago;
    @FXML
    private Button btnLimpiarPago;
    @FXML
    private Button btnrRegistratPago;
    @FXML
    private ComboBox<?> cmbCitasPagos;
    @FXML
    private ComboBox<?> cmbMetodoPago;
    @FXML
    private ComboBox<?> cmbPropietarioRegistarPago;
    @FXML
    private ComboBox<?> cmbPropietariosPagos;
    @FXML
    private TableColumn<?, ?> colFechaPagosPeriodo;
    @FXML
    private TableColumn<?, ?> colMetodoPagosPeriodo;
    @FXML
    private TableColumn<?, ?> colMontoPagosPeriodo;
    @FXML
    private TableColumn<?, ?> colConceptoPagosPeriodo;
    @FXML
    private TableColumn<?, ?> colPropietarioPagosPeriodo;
    @FXML
    private TableView<?> tblPagosPorPeriodo;
    @FXML
    private DatePicker dptDesdePago;
    @FXML
    private DatePicker dptFechaPago;
    @FXML
    private DatePicker dptHastaPago;
    @FXML
    private Label lblTotalPeriodo;
    @FXML
    private TextField txtConceptoPago;
    @FXML
    private TextField txtMontoPago;

    // PESTAÑA 1: PANEL PRINCIPAL

    private ConexionDB proximasCitas;
    private Citas proximaCitaSeleccionada;

    // PESTAÑA 2: CLIENTES

    private ConexionDB clientes;
    private Cliente clienteSeleccionado;

    // PESTAÑA 3: MASCOTAS

    private ConexionDB mascotas;
    private Mascota mascotaSeleccionada;
    private final Map<Integer, String> nombresPropietariosMascotas = new HashMap<>();

    // PESTAÑA 4: AGENDA DE CITAS

    private ConexionDB citas;
    private Citas citaAgendadaSeleccionada;

    // PESTAÑA 5: EXPEDIENTE CLINICO

    private ConexionDB historialAtenciones;
    private ExpedienteClinico historialSeleccionado;

    // PESTAÑA 6: PAGOS

    private ConexionDB pagos;
    private Pagos pagoSeleccionado;

    @FXML
    void initialize() {
        colHora.setCellValueFactory(new PropertyValueFactory<>("hora"));
        colMascota.setCellValueFactory(new PropertyValueFactory<>("idMascota"));
        ColServicio.setCellValueFactory(new PropertyValueFactory<>("tipoServicio"));
        colMedico.setCellValueFactory(new PropertyValueFactory<>("idMedico"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        colIdClientes.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombreClientes.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTelefonoClientes.setCellValueFactory(new PropertyValueFactory<>("telefono"));

        colIdListaMascota.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombreListaMascotas.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEspecieListaMascotas.setCellValueFactory(new PropertyValueFactory<>("especie"));

        colPropietarioListaMascotas.setCellValueFactory(celda -> {
            int idCliente = celda.getValue().getIdCliente();
            String nombre = nombresPropietariosMascotas.get(idCliente);

            String texto = nombre == null
                    ? "ID " + idCliente
                    : nombre + " (ID " + idCliente + ")";

            return new ReadOnlyStringWrapper(texto);
        });

        colHoraAgendarCita.setCellValueFactory(new PropertyValueFactory<>("hora"));
        colMascotaAgendarCita.setCellValueFactory(new PropertyValueFactory<>("idMascota"));
        colServicioAgendarCita.setCellValueFactory(new PropertyValueFactory<>("tipoServicio"));
        colMedicoAgendarCita.setCellValueFactory(new PropertyValueFactory<>("idMedico"));
        colEstadoAgendarCita.setCellValueFactory(new PropertyValueFactory<>("estado"));

        colFechaHistorialAtenciones.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colServicioHistorialAtenciones.setCellValueFactory(new PropertyValueFactory<>("tipoServicio"));
        colMedicoHistorialAtenciones.setCellValueFactory(new PropertyValueFactory<>("idMedico"));

        colFechaPagosPeriodo.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colPropietarioPagosPeriodo.setCellValueFactory(new PropertyValueFactory<>("idCliente"));
        colConceptoPagosPeriodo.setCellValueFactory(new PropertyValueFactory<>("concepto"));
        colMontoPagosPeriodo.setCellValueFactory(new PropertyValueFactory<>("monto"));
        colMetodoPagosPeriodo.setCellValueFactory(new PropertyValueFactory<>("metodoPago"));


        tblProximasCitas.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    cargarDetalleCita();
                })
        );

        tblListaDeClientes.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    seleccionarCliente();
                })
        );

        tblListaMascotas.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    seleccionarMascota();
                })
        );

        tblListadeProximasCitasAgendrCitas.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    seleccionarCitaAgendada();
                })
        );

        tblHistorialAtenciones.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    cargarDetalleHistorialAtenciones();
                })
        );

        tblPagosPorPeriodo.getSelectionModel().selectedItemProperty().addListener(
                ((observable, oldValue, newValue) -> {
                    seleccionarPago();
                })
        );

        // BOTONES DE LA PESTAÑA CLIENTES

        bttnBuscarCliente.setOnAction(event -> buscarCliente());
        btnNuevoCliente.setOnAction(event -> nuevoCliente());
        btnGuardarCambiosNuevoCliente.setOnAction(event -> guardarCliente());
        btnMostrarClientes.setOnAction(event -> mostrarTodosClientes());
        textFieldBuscarIdoNombreCliente.setOnAction(event -> buscarCliente());
        btnEliminarCliente.setOnAction(event -> eliminarCliente());

        // BOTONES DE LA PESTAÑA MASCOTAS

        btnBuscarMascota.setOnAction(event -> buscarMascota());
        btnNuevaMascota.setOnAction(event -> nuevaMascota());
        btnGuardarCambiosMascota.setOnAction(event -> guardarMascota());
        btnMostrarTodoMascota.setOnAction(event -> mostrarTodasMascotas());
        btnEliminarMascota.setOnAction(event -> eliminarMascota());
        txtBuscarIdNombreMascota.setOnAction(event -> buscarMascota());
        textFieldMascotasId.setEditable(false);

        cmbEspecieMascota.setItems(FXCollections.observableArrayList(
                "Perro", "Gato", "Ave", "Conejo", "Roedor", "Reptil", "Otro"));
        cmbEspecieMascota.setEditable(true);
        cmdPropietarioMascota.setConverter(new StringConverter<Cliente>() {

            public String toString(Cliente cliente) {
                return cliente == null ? "" : cliente.getNombre() + " (ID " + cliente.getId() + ")";
            }


            public Cliente fromString(String texto) {
                return null; // El ComboBox no permite escribir propietarios nuevos.
            }
        });

        cargarTodosDatos();

    }



    // PESTAÑA 1: PANEL PRINCIPAL

    private void cargarTblProximasCitas() {
    }

    private void cargarDetalleCita() {
    }

    // PESTAÑA 2: CLIENTES

    private void cargarTblClientes() {
        if (clientes == null) {
            clientes = new ConexionDB();
        }
        try {
            ObservableList<Cliente> listaClientes =
                    FXCollections.observableArrayList(clientes.getClientes());
            tblListaDeClientes.setItems(listaClientes);
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar los clientes: " + e.getMessage(),
                    "Error al cargar clientes", Alert.AlertType.ERROR);
        }
    }


    @FXML
    private void buscarCliente() {
        String busqueda = textFieldBuscarIdoNombreCliente.getText().trim();

        if (busqueda.isEmpty()) {
            mostrarTodosClientes();
            return;
        }

        if (clientes == null) {
            clientes = new ConexionDB();
        }

        try {
            ObservableList<Cliente> resultados =
                    FXCollections.observableArrayList(clientes.buscarClientes(busqueda));

            if (resultados.isEmpty()) {
                mostrarAlerta("No se encontraron clientes con ese ID o nombre.",
                        "Sin resultados", Alert.AlertType.INFORMATION);
                return;
            }

            tblListaDeClientes.setItems(resultados);
            limpiarCliente();

        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al buscar clientes: " + e.getMessage(),
                    "Error SQL", Alert.AlertType.ERROR);
        }
    }



    @FXML
    private void nuevoCliente() {
        limpiarCliente();
        textFieldNombreCliente.requestFocus();
    }


    @FXML
    private void guardarCliente() {
        String nombre = textFieldNombreCliente.getText().trim();
        String telefono = textFieldTelefonoCliente.getText().trim();

        if (nombre.isEmpty()) {
            mostrarAlerta("Debe ingresar el nombre del cliente.",
                    "Dato requerido", Alert.AlertType.WARNING);
            textFieldNombreCliente.requestFocus();
            return;
        }
        if (telefono.isEmpty()) {
            mostrarAlerta("Debe ingresar el telefono del cliente.",
                    "Dato requerido", Alert.AlertType.WARNING);
            textFieldTelefonoCliente.requestFocus();
            return;
        }
        if (nombre.length() > 120 || telefono.length() > 30) {
            mostrarAlerta("El nombre admite hasta 120 caracteres y el telefono hasta 30.",
                    "Texto demasiado largo", Alert.AlertType.WARNING);
            return;
        }

        if (clientes == null) {
            clientes = new ConexionDB();
        }
        try {
            int filasModificadas;
            if (clienteSeleccionado == null) {
                filasModificadas = clientes.insertarCliente(new Cliente(0, nombre, telefono));
            } else {
                filasModificadas = clientes.actualizarCliente(
                        new Cliente(clienteSeleccionado.getId(), nombre, telefono));
            }

            if (filasModificadas > 0) {
                cargarTblClientes();
                limpiarCliente();
                textFieldBuscarIdoNombreCliente.clear();
                mostrarAlerta("Cliente guardado correctamente.",
                        "Operacion exitosa", Alert.AlertType.INFORMATION);
            } else {
                mostrarAlerta("No se guardaron cambios. Compruebe si el registro sigue existiendo "
                                + "o si ya tiene los mismos datos.",
                        "Sin cambios", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al guardar el cliente: " + e.getMessage(),
                    "Error SQL", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void mostrarTodosClientes() {
        textFieldBuscarIdoNombreCliente.clear();
        limpiarCliente();
        cargarTblClientes();
    }
    private void eliminarCliente() {
        Cliente seleccionado = clienteSeleccionado;
        if (seleccionado == null) {
            mostrarAlerta("Primero selecciona un cliente de la tabla.",
                    "Selecciona un cliente", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminacion");
        confirmacion.setHeaderText("Eliminar al cliente: " + seleccionado.getNombre());
        confirmacion.setContentText("ID: " + seleccionado.getId()
                + "\nEsta accion no se puede deshacer.");
        if (tblListaDeClientes.getScene() != null) {
            Window ventana = tblListaDeClientes.getScene().getWindow();
            if (ventana != null) {
                confirmacion.initOwner(ventana);
            }
        }

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
            return;
        }

        if (clientes == null) {
            clientes = new ConexionDB();
        }

        try {
            int filasEliminadas = clientes.eliminarCliente(seleccionado.getId());
            mostrarTodosClientes();

            if (filasEliminadas > 0) {
                mostrarAlerta("Cliente eliminado correctamente.",
                        "Eliminacion exitosa", Alert.AlertType.INFORMATION);
            } else {
                mostrarAlerta("El cliente ya no existe en la base de datos.",
                        "No se encontro el cliente", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            if ("23000".equals(e.getSQLState())) {
                mostrarAlerta("No se puede eliminar al cliente porque tiene "
                                + "mascotas, pagos u otros registros relacionados.",
                        "Cliente con registros relacionados", Alert.AlertType.WARNING);
            } else {
                mostrarAlerta("Error al eliminar el cliente: " + e.getMessage(),
                        "Error SQL", Alert.AlertType.ERROR);
            }
        }
    }

    @FXML
    private void limpiarCliente() {
        clienteSeleccionado = null;
        tblListaDeClientes.getSelectionModel().clearSelection();
        textFieldIdCliente.clear();
        textFieldNombreCliente.clear();
        textFieldTelefonoCliente.clear();
    }

    private void seleccionarCliente() {
        clienteSeleccionado = tblListaDeClientes.getSelectionModel().getSelectedItem();
        if (clienteSeleccionado == null) {
            textFieldIdCliente.clear();
            textFieldNombreCliente.clear();
            textFieldTelefonoCliente.clear();
            return;
        }

        textFieldIdCliente.setText(String.valueOf(clienteSeleccionado.getId()));
        textFieldNombreCliente.setText(
                clienteSeleccionado.getNombre() == null ? "" : clienteSeleccionado.getNombre());
        textFieldTelefonoCliente.setText(
                clienteSeleccionado.getTelefono() == null ? "" : clienteSeleccionado.getTelefono());
    }

    // PESTAÑA 3: MASCOTAS

    private void cargarTblMascotas() {
        if (mascotas == null) {
            mascotas = new ConexionDB();
        }
        try {
            ObservableList<Mascota> listaMascotas =
                    FXCollections.observableArrayList(mascotas.getMascotas());
            tblListaMascotas.setItems(listaMascotas);
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("No se pudieron cargar las mascotas " + e.getMessage(),
                    "Error al cargar mascotas", Alert.AlertType.ERROR);
        }
    }


    private void cargarCombosMascotas() {
        if (clientes == null) {
            clientes = new ConexionDB();
        }

        try {
            Cliente propietarioActual = cmdPropietarioMascota.getValue();

            ObservableList<Cliente> propietarios =
                    FXCollections.observableArrayList(clientes.getClientes());

            nombresPropietariosMascotas.clear();

            for (Cliente cliente : propietarios) {
                nombresPropietariosMascotas.put(
                        cliente.getId(),
                        cliente.getNombre()
                );
            }

            cmdPropietarioMascota.setItems(propietarios);

            if (propietarioActual != null) {
                Cliente propietarioActualizado = null;

                for (Cliente cliente : propietarios) {
                    if (cliente.getId() == propietarioActual.getId()) {
                        propietarioActualizado = cliente;
                        break;
                    }
                }

                cmdPropietarioMascota.setValue(propietarioActualizado);
            }

            tblListaMascotas.refresh();

        } catch (SQLException e) {
            e.printStackTrace();

            mostrarAlerta(
                    "No se pudieron cargar los propietarios: " + e.getMessage(),
                    "Error al cargar propietarios",
                    Alert.AlertType.ERROR
            );
        }
    }



    private void buscarMascota() {
        String criterio = txtBuscarIdNombreMascota.getText().trim();
        if (criterio.isEmpty()) {
            mostrarTodasMascotas();
            return;
        }
        if (mascotas == null) {
            mascotas = new ConexionDB();
        }

        try {
            ObservableList<Mascota> resultados =
                    FXCollections.observableArrayList(mascotas.buscarMascotas(criterio));
            if (resultados.isEmpty()) {
                mostrarAlerta("No se encontraron mascotas con ese ID o nombre.",
                        "Sin resultados", Alert.AlertType.INFORMATION);
                return;
            }
            tblListaMascotas.setItems(resultados);
            limpiarMascota();
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al buscar mascotas: " + e.getMessage(),
                    "Error SQL", Alert.AlertType.ERROR);
        }
    }


    private void nuevaMascota() {
        limpiarMascota();
        textFieldMascotasNombre.requestFocus();

    }

    private void limpiarMascota() {
        mascotaSeleccionada = null;
        tblListaMascotas.getSelectionModel().clearSelection();
        textFieldMascotasId.clear();
        textFieldMascotasNombre.clear();
        cmbEspecieMascota.setValue(null);
        txtrazaMascota.clear();
        txtPesoMascota.clear();
        txtEdadMascota.clear();
        cmdPropietarioMascota.setValue(null);
    }

    private void guardarMascota() {
        String nombre = textFieldMascotasNombre.getText().trim();
        String especie = cmbEspecieMascota.getEditor().getText().trim();
        String raza = txtrazaMascota.getText().trim();
        String pesoTexto = txtPesoMascota.getText().trim().replace(',', '.');
        String edadTexto = txtEdadMascota.getText().trim();
        Cliente propietario = (Cliente) cmdPropietarioMascota.getValue();

        if (nombre.isEmpty()) {
            mostrarAlerta("Ingresa el nombre de la mascota.",
                    "Dato requerido", Alert.AlertType.WARNING);
            textFieldMascotasNombre.requestFocus();
            return;
        }
        if (especie.isEmpty()) {
            mostrarAlerta("Ingresa la especie de la mascota.",
                    "Dato requerido", Alert.AlertType.WARNING);
            cmbEspecieMascota.requestFocus();
            return;
        }
        if (raza.isEmpty()) {
            mostrarAlerta("Ingresa la raza.",
                    "Dato requerido", Alert.AlertType.WARNING);
            txtrazaMascota.requestFocus();
            return;
        }
        if (propietario == null) {
            mostrarAlerta("Selecciona el propietario de la mascota.",
                    "Dato requerido", Alert.AlertType.WARNING);
            cmdPropietarioMascota.requestFocus();
            return;
        }

        final double peso;
        final int edad;
        try {
            peso = Double.parseDouble(pesoTexto);
            edad = Integer.parseInt(edadTexto);
        } catch (NumberFormatException e) {
            mostrarAlerta("El peso debe ser un número y la edad un entero.",
                    "Datos no válidos", Alert.AlertType.WARNING);
            return;
        }
        if (!Double.isFinite(peso) || peso <= 0) {
            mostrarAlerta("El peso debe ser mayor que cero.",
                    "Peso no válido", Alert.AlertType.WARNING);
            txtPesoMascota.requestFocus();
            return;
        }
        if (edad < 0) {
            mostrarAlerta("La edad debe ser mayor que cero.",
                    "Edad no válida", Alert.AlertType.WARNING);
            txtEdadMascota.requestFocus();
            return;
        }

        if (mascotas == null) {
            mascotas = new ConexionDB();
        }
        try {
            int id = mascotaSeleccionada == null ? 0 : mascotaSeleccionada.getId();
            Mascota dato = new Mascota(id, nombre, especie, raza, peso,
                    edad, propietario.getId());
            int filas = mascotaSeleccionada == null
                    ? mascotas.insertarMascota(dato)
                    : mascotas.actualizarMascota(dato);

            if (filas > 0) {
                cargarTblMascotas();
                limpiarMascota();
                txtBuscarIdNombreMascota.clear();
                mostrarAlerta("Mascota guardada correctamente.",
                        "Operación exitosa", Alert.AlertType.INFORMATION);
            } else {
                mostrarAlerta("No se guardaron cambios. Comprueba que la mascota siga existiendo.",
                        "Sin cambios", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error al guardar la mascota: " + e.getMessage(),
                    "Error SQL", Alert.AlertType.ERROR);
        }
    }


    private void mostrarTodasMascotas() {
        txtBuscarIdNombreMascota.clear();
        limpiarMascota();
        cargarCombosMascotas();
        cargarTblMascotas();
    }


    private void seleccionarMascota() {
        mascotaSeleccionada = tblListaMascotas.getSelectionModel().getSelectedItem();
        if (mascotaSeleccionada == null) {
            textFieldMascotasId.clear();
            textFieldMascotasNombre.clear();
            cmbEspecieMascota.setValue(null);
            txtrazaMascota.clear();
            txtPesoMascota.clear();
            txtEdadMascota.clear();
            cmdPropietarioMascota.setValue(null);
            return;
        }

        textFieldMascotasId.setText(
                String.valueOf(mascotaSeleccionada.getId())
        );

        textFieldMascotasNombre.setText(
                mascotaSeleccionada.getNombre()
        );

        cmbEspecieMascota.setValue(
                mascotaSeleccionada.getEspecie()
        );

        txtrazaMascota.setText(
                mascotaSeleccionada.getRaza()
        );

        txtPesoMascota.setText(
                String.valueOf(mascotaSeleccionada.getPeso())
        );

        txtEdadMascota.setText(
                String.valueOf(mascotaSeleccionada.getEdad())
        );

        Cliente propietarioSeleccionado = null;

        for (Cliente cliente : cmdPropietarioMascota.getItems()) {
            if (cliente.getId() == mascotaSeleccionada.getIdCliente()) {
                propietarioSeleccionado = cliente;
                break;
            }
        }

        cmdPropietarioMascota.setValue(propietarioSeleccionado);

    }
    private void eliminarMascota() {
        Mascota seleccionada = mascotaSeleccionada;
        if (seleccionada == null) {
            mostrarAlerta("Selecciona primero una mascota de la tabla.",
                    "Sin selección", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("Eliminar a " + seleccionada.getNombre());
        confirmacion.setContentText("ID: " + seleccionada.getId()
                + "\nEsta acción no se puede deshacer.");
        if (tblListaMascotas.getScene() != null) {
            Window ventana = tblListaMascotas.getScene().getWindow();
            if (ventana != null) {
                confirmacion.initOwner(ventana);
            }
        }
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
            return;
        }

        if (mascotas == null) {
            mascotas = new ConexionDB();
        }
        try {
            int filas = mascotas.eliminarMascota(seleccionada.getId());
            if (filas > 0) {
                mostrarTodasMascotas();
                mostrarAlerta("Mascota eliminada correctamente.",
                        "Eliminación exitosa", Alert.AlertType.INFORMATION);
            } else {
                mostrarTodasMascotas();
                mostrarAlerta("La mascota ya no existe en la base de datos.",
                        "No encontrada", Alert.AlertType.INFORMATION);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            if ("23000".equals(e.getSQLState())) {
                mostrarAlerta("No se puede eliminar la mascota porque tiene citas, "
                                + "expedientes u otros registros asociados.",
                        "Mascota con registros relacionados", Alert.AlertType.WARNING);
            } else {
                mostrarAlerta("Error al eliminar la mascota: " + e.getMessage(),
                        "Error SQL", Alert.AlertType.ERROR);
            }
        }
    }


    // PESTAÑA 4: AGENDA DE CITAS

    private void cargarTblCitas() {
    }

    private void cargarCombosCitas() {
    }

    private void nuevaCita() {
    }

    private void guardarCita() {
    }

    private void consultarCitas() {
    }

    private void seleccionarCitaAgendada() {
    }

    // PESTAÑA 5: EXPEDIENTE CLINICO

    private void cargarTblHistorialAtenciones() {
    }

    private void cargarCombosExpediente() {
    }

    private void buscarExpediente() {
    }

    private void cargarDetalleHistorialAtenciones() {
    }

    private void guardarConsulta() {
    }

    private void guardarSeguimiento() {
    }

    private void guardarVacunas() {
    }

    // PESTAÑA 6: PAGOS

    private void cargarTblPagos() {
    }

    private void cargarCombosPagos() {
    }

    private void registrarPago() {
    }

    private void limpiarPago() {
    }

    private void consultarPagos() {
    }

    private void seleccionarPago() {
    }

    private void actualizarTotalPagos() {
    }

    // METODOS GENERALES

    private void cargarTodosDatos() {
        cargarTblClientes();
        cargarTblMascotas();
        cargarCombosMascotas();
    }

    private void mostrarAlerta(String mensaje, String titulo,
                               Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        if (tblListaDeClientes.getScene() != null) {
            Window ventana = tblListaDeClientes.getScene().getWindow();
            if (ventana != null) {
                alerta.initOwner(ventana);
            }
        }
        alerta.showAndWait();
    }

}
