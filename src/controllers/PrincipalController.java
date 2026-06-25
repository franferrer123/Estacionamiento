package controllers;

import exceptions.VehiculoDuplicadoException;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.Auto;
import models.Camioneta;
import models.Estacionamiento;
import models.Moto;
import models.SerializableCSV;
import models.Vehiculo;
import utils.ServicioCSV;

/**
 * FXML Controller class
 *
 * @author facundo
 */
public class PrincipalController implements Initializable {

    @FXML
    private Button btnAgregar;

    @FXML
    private Button btnModificar;

    @FXML
    private Button btnEliminar;

    @FXML
    private ListView<Vehiculo> listViewVehiculos;

    private Estacionamiento estacionamiento;
    
    private ServicioCSV<SerializableCSV> servicio;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.estacionamiento = new Estacionamiento();
        this.servicio = new ServicioCSV<>(); 
        this.cargarDatos();
        this.refrescarLista();
    }

    @FXML
    private void agregarVehiculo(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formulario.fxml"));
            Parent root = loader.load();

            FormularioController controller = loader.getController();

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Agregar Vehículo");
            stage.setScene(new Scene(root));
            
            stage.showAndWait();

            Vehiculo nuevo = controller.getVehiculo();
            
            if (nuevo != null) {
                if (!this.estacionamiento.getVehiculos().contains(nuevo)) {
                    this.estacionamiento.agregarVehiculo(nuevo);
                    this.guardarDatos();
                    this.refrescarLista();
                }
         
            }

        } catch (IOException | VehiculoDuplicadoException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void modificarVehiculo(ActionEvent event) {
        Vehiculo seleccionado = this.listViewVehiculos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formulario.fxml"));
                Parent root = loader.load();

                FormularioController controller = loader.getController();
                
                controller.setVehiculoOriginal(seleccionado);

                Stage stage = new Stage();
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.setTitle("Modificar Vehículo");
                stage.setScene(new Scene(root));
                stage.showAndWait();
                
                Vehiculo resultado= controller.getVehiculo();
                System.out.println(resultado);
                if(resultado!=null)
                {
                    if(!this.estacionamiento.getVehiculos().contains(resultado)){
                    this.estacionamiento.getVehiculos().add(resultado);
                    }
                    this.guardarDatos();
                    this.refrescarLista();
                }
                
    

            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    
    @FXML
    private void eliminarVehiculo(ActionEvent a){
            Vehiculo vehiculo = this.listViewVehiculos.getSelectionModel().getSelectedItem();
        
           if(vehiculo != null){
               
               Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
               alerta.setTitle("Confirmar eliminacion");
               alerta.setHeaderText("Estas seguro que quiere eliminar al vehiculo?");
               alerta.setContentText(vehiculo.toString());
                           
               Optional<ButtonType> resultado= alerta.showAndWait();
               
               if(resultado.isPresent() && resultado.get()== ButtonType.OK){
                this.estacionamiento.eliminarVehiculo(vehiculo);
                this.guardarDatos();
                this.refrescarLista();
               } 
        }
        
    }
    
    public void guardarDatos() {
        List<SerializableCSV> datos = new ArrayList<>();

        for (Vehiculo v : this.estacionamiento.getVehiculos()) {
            if (v instanceof SerializableCSV s) {
                datos.add(s);
            }
        }

        try {
            this.servicio.guardar("vehiculos.csv", datos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    

  
  public void cargarDatos() {
    List<Vehiculo> vehiculos = new ArrayList<>();

    try {
        for (String linea : this.servicio.cargar("vehiculos.csv")) {
            if (linea == null || linea.isEmpty()) continue;

            String[] partes = linea.split(";");
            String tipo = partes[0];
            
            Vehiculo v = null;
            switch (tipo) {
                case "Auto":
                    v = new Auto().fromCSV(linea);
                    break;
                case "Moto":
                    v = new Moto().fromCSV(linea);
                    break;
                case "Camioneta":
                    v = new Camioneta().fromCSV(linea);
                    break;
                default:
                    System.out.println("Tipo desconocido: " + tipo);
            }

            if (v != null) vehiculos.add(v);
        }

        this.estacionamiento = new Estacionamiento();
        this.estacionamiento.getVehiculos().addAll(vehiculos);
        this.refrescarLista();

    } catch (IOException e) {
        e.printStackTrace();
    }
}



    private void refrescarLista() {
        this.listViewVehiculos.getItems().clear();
        this.listViewVehiculos.getItems().addAll(this.estacionamiento.getVehiculos());
    }
}