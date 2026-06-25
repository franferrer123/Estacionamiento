package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.Auto;
import models.Camioneta;
import models.Moto;
import models.Vehiculo;


public class FormularioController {

    @FXML
    private TextField txtPatente;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtModelo;

    @FXML
    private TextField txtHoras;

    @FXML
    private TextField txtPrecioHora;

    @FXML
    private TextField txtDatoExtra;

    @FXML
    private ChoiceBox<String> cbTipo;

    @FXML
    private Button btnAceptar;
    
    @FXML
    private Label lblDatoExtra;

    @FXML
    private Button btnCancelar;

    private Vehiculo vehiculo;
   

    @FXML
    public void initialize() {
        
        this.cbTipo.getItems().addAll("Auto", "Camioneta", "Moto");
        
        this.cbTipo.setValue("Auto");

        this.btnAceptar.setOnAction(e -> aceptar());
        this.btnCancelar.setOnAction(e -> cancelar());
    }
    
    @FXML
    public void onTipoCambiado() {
        
        actualizarEtiquetaDatoExtra(this.cbTipo.getValue());
        
        
    }

private void actualizarEtiquetaDatoExtra(String tipo) {
    switch (tipo) {
        case "Auto" -> this.lblDatoExtra.setText("Cantidad de puertas:");
        case "Camioneta" -> this.lblDatoExtra.setText("Capacidad de carga (kg):");
        case "Moto" -> this.lblDatoExtra.setText("Cilindrada (cc):");
        default -> this.lblDatoExtra.setText("Dato extra:");
    }
}

    public void setVehiculoOriginal(Vehiculo v) {
        
        this.vehiculo = v;
        
        this.txtPatente.setDisable(true);
        
        if (v != null) 
        {
            this.txtPatente.setText(v.getPatente());
            this.txtMarca.setText(v.getMarca());
            this.txtModelo.setText(v.getModelo());
            this.txtHoras.setText(String.valueOf(v.getHoras()));
            this.txtPrecioHora.setText(String.valueOf(v.getPrecioHora()));

            if (v instanceof Auto auto) {
                this.cbTipo.setValue("Auto");
                this.txtDatoExtra.setText(String.valueOf(auto.getPuertas()));
            } else if (v instanceof Camioneta cam) {
                this.cbTipo.setValue("Camioneta");
                this.txtDatoExtra.setText(String.valueOf(cam.getCapacidadCarga()));
            } else if (v instanceof Moto moto) {
                this.cbTipo.setValue("Moto");
                this.txtDatoExtra.setText(String.valueOf(moto.getCilindrada()));
            }
        }
    }

    @FXML
    private void aceptar() {
        String patente = this.txtPatente.getText();
        String marca = this.txtMarca.getText();
        String modelo = this.txtModelo.getText();
        int horas = Integer.parseInt(this.txtHoras.getText());
        double precioHora = Double.parseDouble(this.txtPrecioHora.getText());
        String tipo = cbTipo.getValue();

    if (vehiculo != null) 
    {
    vehiculo.setMarca(marca);
    vehiculo.setModelo(modelo);
    vehiculo.setHoras(horas);
    vehiculo.setPrecioHora(precioHora);

        switch (tipo) {
            case "Auto" -> ((Auto) vehiculo).setPuertas(Integer.parseInt(this.txtDatoExtra.getText()));
            case "Camioneta" -> ((Camioneta) vehiculo).setCapacidadCarga(Double.parseDouble(this.txtDatoExtra.getText()));
            case "Moto" -> ((Moto) vehiculo).setCilindrada(Integer.parseInt(this.txtDatoExtra.getText()));
        }

    } else {
        switch (tipo) {
            case "Auto" -> this.vehiculo = new Auto(patente, marca, modelo, horas, precioHora, Integer.parseInt(this.txtDatoExtra.getText()));
            case "Camioneta" -> this.vehiculo = new Camioneta(patente, marca, modelo, horas, precioHora, Double.parseDouble(this.txtDatoExtra.getText()));
            case "Moto" -> this.vehiculo = new Moto(patente, marca, modelo, horas, precioHora, Integer.parseInt(this.txtDatoExtra.getText()));
        }
    }

        cerrar();
    }

    @FXML
    private void cancelar() {
        this.vehiculo = null;
        cerrar();
    }

    private void cerrar() {
        Stage stage = (Stage) this.btnCancelar.getScene().getWindow();
        stage.close();
    }

    public Vehiculo getVehiculo() {
        return this.vehiculo;
    }
}

