/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

public class Camioneta extends Vehiculo implements SerializableCSV {
    private double capacidadCarga;

    public Camioneta(String patente, String marca, String modelo, int horas, double precioHora, double capacidadCarga) {
        super(patente, marca, modelo, horas, precioHora);
        this.capacidadCarga = capacidadCarga;
    }
    
    public Camioneta(){}

    public double getCapacidadCarga() { return capacidadCarga; }
    public void setCapacidadCarga(double capacidadCarga) { this.capacidadCarga = capacidadCarga; }

    @Override
    public double calcularCostoTotal() {
        return getHoras() * getPrecioHora() * 1.3;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("capacidad=").append(capacidadCarga);
        sb.append('}');
        return sb.toString();
    }
    
    @Override
    public String toCSV() {
        return String.join(";","Camioneta", getPatente(), getMarca(), getModelo(),
                String.valueOf(getHoras()), String.valueOf(getPrecioHora()),
                String.valueOf(capacidadCarga));
}
 
    @Override
    public Camioneta fromCSV(String linea) {
        String[] p = linea.split(";");
        return new Camioneta(
                p[1], // patente
                p[2], // marca
                p[3], // modelo
                Integer.parseInt(p[4]), // horas
                Double.parseDouble(p[5]), // precioHora
                Double.parseDouble(p[6]) // capacidadCarga
        );
    }
}