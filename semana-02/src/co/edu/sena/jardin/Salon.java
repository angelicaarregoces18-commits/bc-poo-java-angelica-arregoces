package co.edu.sena.jardin;

public class Salon {
    private String codigo;
    private int capacidadMaxima;
    private String nivelEducativo;
    private boolean tieneAireAcondicionado;

    public Salon(String codigo, int capacidad, String nivel) {
        this.codigo = codigo;
        this.capacidadMaxima = capacidad;
        this.nivelEducativo = nivel;
        this.tieneAireAcondicionado = true;
    }

    public String getInformacionSalon() {
        return "Salón " + codigo + " - Nivel: " + nivelEducativo +
                " (Capacidad: " + capacidadMaxima + ")";
    }

    public boolean puedeAlbergar(int cantidadNiños) {
        return cantidadNiños <= capacidadMaxima;
    }

    // Getters y setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public int getCapacidadMaxima() { return capacidadMaxima; }
    public void setCapacidadMaxima(int capacidadMaxima) { this.capacidadMaxima = capacidadMaxima; }
    public String getNivelEducativo() { return nivelEducativo; }
    public void setNivelEducativo(String nivelEducativo) { this.nivelEducativo = nivelEducativo; }
    public boolean isTieneAireAcondicionado() { return tieneAireAcondicionado; }
    public void setTieneAireAcondicionado(boolean tieneAireAcondicionado) {
        this.tieneAireAcondicionado = tieneAireAcondicionado;
    }
}
