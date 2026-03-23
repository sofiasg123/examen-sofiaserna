/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package factura;

/**
 *
 * @author sofiasg
 */
public class Factura {

    /**
     * @return the numeroFactura
     */
    public String getNumeroFactura() {
        return numeroFactura;
    }

    /**
     * @param numeroFactura the numeroFactura to set
     */
    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    /**
     * @return the fecha
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * @param fecha the fecha to set
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * @return the baseImporte
     */
    public double getBaseImporte() {
        return baseImporte;
    }

    /**
     * @param baseImporte the baseImporte to set
     */
    public void setBaseImporte(double baseImporte) {
        this.baseImporte = baseImporte;
    }

    /**
     * @return the totalConIVA
     */
    public double getTotalConIVA() {
        return totalConIVA;
    }

    /**
     * @param totalConIVA the totalConIVA to set
     */
    public void setTotalConIVA(double totalConIVA) {
        this.totalConIVA = totalConIVA;
    }
    private String numeroFactura;
    private String fecha;
    private double baseImporte;
    private double totalConIVA;
    
    public Factura(String numero, String fecha, double importe) {
        numeroFactura = numero;
        this.fecha = fecha;
        baseImporte = importe;
        totalConIVA = baseImporte * IVA; // IVA del 21%
    }
    private static final double IVA = 1.21;
    
    public void mostrarFactura() {
        System.out.println("Factura Nº: " + getNumeroFactura());
        System.out.println("Fecha: " + getFecha());
        System.out.println("Base Imponible: " + getBaseImporte() + " €");
        System.out.println("Total con IVA: " + getTotalConIVA() + " €");
    }
    
    public void actualizarBase(double nuevoImporte, String nuevaFecha) {
        setBaseImporte(nuevoImporte);
        setTotalConIVA(getBaseImporte() * IVA);
    }
    
    public double getIVA() {
        return getTotalConIVA() - getBaseImporte();
    }
    
    public void marcarPagada() {
        System.out.println("Factura " + getNumeroFactura() + " marcada como PAGADA");
        // Este método podría hacer más cosas en el futuro
    }
}

