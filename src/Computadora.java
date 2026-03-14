/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mayqm
 */
import java.math.BigDecimal;

public class Computadora extends Dispositivo {

    private int memoriaRamGB;
    private static final double CARGO_LIMPIEZA = 150.00;

    public Computadora(String codigoRef, String marca, BigDecimal costoBase, int memoriaRamGB) {
        super(codigoRef, marca, costoBase);
        this.memoriaRamGB = memoriaRamGB;
    }

    public int getMemoriaRamGB() { return memoriaRamGB; }
    public void setMemoriaRamGB(int memoriaRamGB) { this.memoriaRamGB = memoriaRamGB; }

    @Override
    public double calcularCostoReparacion() {
        return getCostoRevisionBase().doubleValue() + CARGO_LIMPIEZA;
    }
}
