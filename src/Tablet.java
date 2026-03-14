/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mayqm
 */
import java.math.BigDecimal;

public class Tablet extends Dispositivo {

    private BigDecimal pulgadasPantalla;
    private static final double DESCUENTO_DIAGNOSTICO = 25.00;

    public Tablet(String codigoRef, String marca, BigDecimal costoBase, BigDecimal pulgadasPantalla) {
        super(codigoRef, marca, costoBase);
        this.pulgadasPantalla = pulgadasPantalla;
    }

    public BigDecimal getPulgadasPantalla() { return pulgadasPantalla; }
    public void setPulgadasPantalla(BigDecimal pulgadasPantalla) { this.pulgadasPantalla = pulgadasPantalla; }


    @Override //aquí ME OBLIGÓ A PONER ESO PERO NO SE PORQUE
    public double calcularCostoReparacion() {
        return getCostoRevisionBase().doubleValue() - DESCUENTO_DIAGNOSTICO;
    }
}