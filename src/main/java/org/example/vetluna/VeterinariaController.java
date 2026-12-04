package org.example.vetluna;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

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
    private TableView<?> tblListaDeClientes;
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
    private ComboBox<?> cmbEspecieMascota;
    @FXML
    private ComboBox<?> cmdPropietarioMascota;
    @FXML
    private TableColumn<?, ?> colEspecieListaMascotas;
    @FXML
    private TableColumn<?, ?> colIdListaMascota;
    @FXML
    private TableColumn<?, ?> colNombreListaMascotas;
    @FXML
    private TableColumn<?, ?> colPropietarioListaMascotas;
    @FXML
    private TableView<?> tblListaMascotas;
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
        colPropietarioListaMascotas.setCellValueFactory(new PropertyValueFactory<>("idCliente"));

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

    }

}
