package co.edu.sena.jardin;

public class Actividad {
    private String nombre;
    private String tipo;
    private int duracionMinutos;
    private String materialRequerido;

    public Actividad(String nombre, String tipo, int duracion, String material) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.duracionMinutos = duracion;
        this.materialRequerido = material;
    }

    public boolean esActividadLarga() {
        return duracionMinutos > 60;
    }

    public String getDescripcion() {
        return nombre + " (" + tipo + ") - " + duracionMinutos + " min";
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public int getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos(int duracionMinutos) { this.duracionMinutos = duracionMinutos; }
    public String getMaterialRequerido() { return materialRequerido; }
    public void setMaterialRequerido(String materialRequerido) { this.materialRequerido = materialRequerido; }
}