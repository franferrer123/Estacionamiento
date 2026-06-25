/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

public class Auto extends Vehiculo implements SerializableCSV {
    private int puertas;

    public Auto(String patente, String marca, String modelo, int horas, double precioHora, int puertas) {
        super(patente, marca, modelo, horas, precioHora);
        this.puertas = puertas;
    }
    
    public Auto(){
    }

    public int getPuertas() { return puertas; }
    public void setPuertas(int puertas) { this.puertas = puertas; }

    @Override
    public double calcularCostoTotal() {
        return getHoras() * getPrecioHora() * 1.2;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("puertas=").append(puertas);
        sb.append('}');
        return sb.toString();
    }
    
    @Override
    public String toCSV() {
    return String.join(";","Auto", getPatente(), getMarca(), getModelo(),
            String.valueOf(getHoras()), String.valueOf(getPrecioHora()),
            String.valueOf(puertas));
}

    @Override
    public Auto fromCSV(String linea) {
        String[] p = linea.split(";");
        return new Auto(p[1], p[2], p[3],
                Integer.parseInt(p[4]), Double.parseDouble(p[5]), Integer.parseInt(p[6]));
    }
    
    
    
}
