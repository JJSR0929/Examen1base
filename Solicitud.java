
package examen;

public class Solicitud {
    private int codigoConsecutivo, cantidad;
    private String id, codigoMedicamento, nombreMedicamento, fecha, estado;
    
     public Solicitud(int codigoConsecutivo, String id, String codigoMedicamento, 
                    String nombreMedicamento, String fecha, int cantidad, String estado) {
        this.codigoConsecutivo = codigoConsecutivo;
        this.id = id;
        this.codigoMedicamento = codigoMedicamento;
        this.nombreMedicamento = nombreMedicamento;
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.estado = estado;
        
        
    }

    public int getCodigoConsecutivo() {
        return codigoConsecutivo;
    }

    public void setCodigoConsecutivo(int codigoConsecutivo) {
        this.codigoConsecutivo = codigoConsecutivo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCodigoMedicamento() {
        return codigoMedicamento;
    }

    public void setCodigoMedicamento(String codigoMedicamento) {
        this.codigoMedicamento = codigoMedicamento;
    }

    public String getNombreMedicamento() {
        return nombreMedicamento;
    }

    public void setNombreMedicamento(String nombreMedicamento) {
        this.nombreMedicamento = nombreMedicamento;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    @Override
    public String toString() {
        return "Código: " + codigoConsecutivo + 
               ", ID: " + id + 
               ", Medicamento: " + nombreMedicamento + " (" + codigoMedicamento + ")" +
               ", Fecha: " + fecha + 
               ", Cantidad: " + cantidad + 
               ", Estado: " + estado;
    }
     
    
}

