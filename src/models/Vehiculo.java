/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;


public abstract class Vehiculo {
    private final String patente;
    private String marca;
    private String modelo;
    private int horas;
    private double precioHora;

    public Vehiculo(String patente, String marca, String modelo, int horas, double precioHora) {
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.horas = horas;
        this.precioHora = precioHora;
    }
    
   
    
    public Vehiculo(){this.patente="";}

    public String getPatente() { return patente; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public int getHoras() { return horas; }
    public void setHoras(int horas) { this.horas = horas; }
    public double getPrecioHora() { return precioHora; }
    public void setPrecioHora(double precioHora) { this.precioHora = precioHora; }

    public abstract double calcularCostoTotal();

    public String getDescripcion() {
        return String.format("%s - %s %s", patente, marca, modelo);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehiculo v = (Vehiculo) o;
        return patente.equalsIgnoreCase(v.patente)
                && marca.equalsIgnoreCase(v.marca)
                && modelo.equalsIgnoreCase(v.modelo);
    }

    @Override
    public int hashCode() {
        return patente.hashCode() + marca.hashCode() + modelo.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vehiculo{");
        sb.append("patente=").append(patente);
        sb.append(", marca=").append(marca);
        sb.append(", modelo=").append(modelo);
        sb.append(", horas=").append(horas);
        sb.append(", precioHora=").append(precioHora);
        sb.append('}');
        return sb.toString();
    }
    
    
    
}

