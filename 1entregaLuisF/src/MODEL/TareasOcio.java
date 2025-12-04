package MODEL;

public class TareasOcio  extends Tareas{
    private String ubicacion;
    private  Double presupuesto;

    public TareasOcio() {

    }

    public TareasOcio(String ubicacion, Double presupuesto) {
        this.ubicacion = ubicacion;
        this.presupuesto = presupuesto;
    }

    public TareasOcio(int id, String titulo, String descripcion, String fecha, Prioridad prioridad, boolean completada, String ubicacion, Double presupuesto) {
        super(id, titulo, descripcion, fecha, prioridad, completada);
        this.ubicacion = ubicacion;
        this.presupuesto = presupuesto;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(Double presupuesto) {
        this.presupuesto = presupuesto;
    }

    @Override
    public String toString() {
        return "TareasOcio [ubicacion=" + ubicacion + ", presupuesto=" + presupuesto + "]";
    }
}
