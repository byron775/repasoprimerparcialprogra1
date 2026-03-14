/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mayqm
 */
import java.math.BigDecimal;

public abstract class Dispositivo {

    private String codigoRef;
    private String marca;
    private BigDecimal costoRevisionBase;

 
    public Dispositivo(String codigoRef, String marca, BigDecimal costoRevisionBase) {
        this.codigoRef = codigoRef;
        this.marca = marca;
        setCostoRevisionBase(costoRevisionBase); 
    }

   
    public String getCodigoRef() { return codigoRef; }
    public String getMarca() { return marca; }
    public BigDecimal getCostoRevisionBase() { return costoRevisionBase; }
    public void setCodigoRef(String codigoRef) { this.codigoRef = codigoRef; }
    public void setMarca(String marca) { this.marca = marca; }

    public void setCostoRevisionBase(BigDecimal costoRevisionBase) {
        BigDecimal minimo = new BigDecimal("50.00");
        if (costoRevisionBase.compareTo(minimo) < 0) {
            throw new IllegalArgumentException("El costo base no puede ser menor a Q50.00");
        }
        this.costoRevisionBase = costoRevisionBase;
    }

    public abstract double calcularCostoReparacion();
}
