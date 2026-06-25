/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

public class Moto extends Vehiculo implements SerializableCSV{
    private int cilindrada;

    public Moto(String patente, String marca, String modelo, int horas, double precioHora, int cilindrada) {
        super(patente, marca, modelo, horas, precioHora);
        this.cilindrada = cilindrada;
    }
    
    public Moto(){
    }

    public int getCilindrada() { return cilindrada; }
    public void setCilindrada(int cilindrada) { this.cilindrada = cilindrada; }

    @Override
    public double calcularCostoTotal() {
        return getHoras() * getPrecioHora() * 1.1;
    
    }
    
    @Override
    public String toCSV() {
    return String.join(";","Moto", getPatente(), getMarca(), getModelo(),
            String.valueOf(getHoras()), String.valueOf(getPrecioHora()),
            String.valueOf(cilindrada));
}
    
    @Override
    public  Moto fromCSV(String linea) {
    String[] p = linea.split(";");
    return new Moto(
            p[1], // patente
            p[2], // marca
            p[3], // modelo
            Integer.parseInt(p[4]), // horas
            Double.parseDouble(p[5]), // precioHora
            Integer.parseInt(p[6]) // cilindrada
    );
}
    
        @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("cilindrada=").append(cilindrada);
        sb.append('}');
        return sb.toString();
    }
}

