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


    @FXML
    void initialize() {
        assert ColServicio != null : "fx:id=\"ColServicio\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert btnBuscarMascota != null : "fx:id=\"btnBuscarMascota\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert btnConsultarCitasAgendarCita != null : "fx:id=\"btnConsultarCitasAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert btnGuardarCambiosMascota != null : "fx:id=\"btnGuardarCambiosMascota\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert btnGuardarCambiosNuevoCliente != null : "fx:id=\"btnGuardarCambiosNuevoCliente\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert btnGuardarCitaAagendarCita != null : "fx:id=\"btnGuardarCitaAagendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert btnMostrarClientes != null : "fx:id=\"btnMostrarClientes\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert btnMostrarTodoMascota != null : "fx:id=\"btnMostrarTodoMascota\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert btnNuevaCitaAgendarCita != null : "fx:id=\"btnNuevaCitaAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert btnNuevaMascota != null : "fx:id=\"btnNuevaMascota\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert btnNuevoCliente != null : "fx:id=\"btnNuevoCliente\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert bttnBuscarCliente != null : "fx:id=\"bttnBuscarCliente\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert cmbEspecieMascota != null : "fx:id=\"cmbEspecieMascota\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert cmbEstadoAgendarCita != null : "fx:id=\"cmbEstadoAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert cmbHoraAgendarCita != null : "fx:id=\"cmbHoraAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert cmbServicioAgendarCita != null : "fx:id=\"cmbServicioAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert cmdMascotaAgendarCita != null : "fx:id=\"cmdMascotaAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert cmdMedicoAgendarCita != null : "fx:id=\"cmdMedicoAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert cmdPropietarioMascota != null : "fx:id=\"cmdPropietarioMascota\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colEspecieListaMascotas != null : "fx:id=\"colEspecieListaMascotas\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colEstado != null : "fx:id=\"colEstado\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colEstadoAgendarCita != null : "fx:id=\"colEstadoAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colHora != null : "fx:id=\"colHora\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colHoraAgendarCita != null : "fx:id=\"colHoraAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colIdClientes != null : "fx:id=\"colIdClientes\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colIdListaMascota != null : "fx:id=\"colIdListaMascota\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colMascota != null : "fx:id=\"colMascota\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colMascotaAgendarCita != null : "fx:id=\"colMascotaAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colMedico != null : "fx:id=\"colMedico\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colMedicoAgendarCita != null : "fx:id=\"colMedicoAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colNombreClientes != null : "fx:id=\"colNombreClientes\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colNombreListaMascotas != null : "fx:id=\"colNombreListaMascotas\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colPropietarioListaMascotas != null : "fx:id=\"colPropietarioListaMascotas\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colServicioAgendarCita != null : "fx:id=\"colServicioAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert colTelefonoClientes != null : "fx:id=\"colTelefonoClientes\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert drpFechaAgendarCita != null : "fx:id=\"drpFechaAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert dtpFechaConsultarAgendarCita != null : "fx:id=\"dtpFechaConsultarAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert tblListaDeClientes != null : "fx:id=\"tblListaDeClientes\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert tblListaMascotas != null : "fx:id=\"tblListaMascotas\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert tblListadeProximasCitasAgendrCitas != null : "fx:id=\"tblListadeProximasCitasAgendrCitas\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert tblProximasCitas != null : "fx:id=\"tblProximasCitas\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert textFieldBuscarIdoNombreCliente != null : "fx:id=\"textFieldBuscarIdoNombreCliente\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert textFieldIdCliente != null : "fx:id=\"textFieldIdCliente\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert textFieldMascotasId != null : "fx:id=\"textFieldMascotasId\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert textFieldMascotasNombre != null : "fx:id=\"textFieldMascotasNombre\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert textFieldNombreCliente != null : "fx:id=\"textFieldNombreCliente\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert textFieldTelefonoCliente != null : "fx:id=\"textFieldTelefonoCliente\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert txtBuscarIdNombreMascota != null : "fx:id=\"txtBuscarIdNombreMascota\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert txtEdadMascota != null : "fx:id=\"txtEdadMascota\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert txtMotivoAgendarCita != null : "fx:id=\"txtMotivoAgendarCita\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert txtPesoMascota != null : "fx:id=\"txtPesoMascota\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";
        assert txtrazaMascota != null : "fx:id=\"txtrazaMascota\" was not injected: check your FXML file 'VeterinariaApplication-view.fxml'.";


    }

}
