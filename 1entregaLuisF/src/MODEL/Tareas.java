package MODEL;

public class Tareas {
    /*
    - id: número único
- titulo
- descripción
- fecha: definido como String
- prioridad: Enum con las siguientes posibilidades: Baja, Media, Alta
- completada: boolean que por defecto está marcado como fals

     */
private int id;
private String titulo;
private String descripcion , fecha;
private Prioridad prioridad;
private boolean completada;

    public Tareas() {
    }


    public Tareas(int id, String titulo, String descripcion, String fecha, Prioridad prioridad, boolean completada) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.prioridad = prioridad;
        this.completada = completada;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    @Override
    public String toString() {
        return "Tareas [id=" + id + ", titulo=" + titulo + ", descripcion=" + descripcion + ", fecha=" + fecha
                + ", prioridad=" + prioridad + ", completada=" + completada + "]";
    }

}
