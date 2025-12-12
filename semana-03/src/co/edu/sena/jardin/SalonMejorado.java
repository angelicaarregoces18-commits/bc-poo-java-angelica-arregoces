package co.edu.sena.jardin;

public class SalonMejorado {
    // Atributos PRIVADOS
    private String codigo;
    private int capacidadMaxima;
    private String nivelEducativo;
    private boolean aireAcondicionado;
    private boolean disponible;

    // Constructor PRINCIPAL (con validación en setters)
    public SalonMejorado(String codigo, int capacidadMaxima, String nivelEducativo,
                         boolean aireAcondicionado) {
        setCodigo(codigo);
        setCapacidadMaxima(capacidadMaxima);
        setNivelEducativo(nivelEducativo);
        setAireAcondicionado(aireAcondicionado);
        this.disponible = true;
    }

    // Constructor ALTERNATIVO (sin aire acondicionado especificado)
    public SalonMejorado(String codigo, int capacidadMaxima, String nivelEducativo) {
        this(codigo, capacidadMaxima, nivelEducativo, true); // Por defecto con aire
    }

    // GETTERS
    public String getCodigo() { return codigo; }
    public int getCapacidadMaxima() { return capacidadMaxima; }
    public String getNivelEducativo() { return nivelEducativo; }
    public boolean isAireAcondicionado() { return aireAcondicionado; }
    public boolean isDisponible() { return disponible; }

    // SETTERS con VALIDACIÓN
    public void setCodigo(String codigo) {
        if (codigo == null || !codigo.matches("[A-Z]-\\d{3}")) {
            throw new IllegalArgumentException("Código debe ser A-001, B-102, etc.");
        }
        this.codigo = codigo;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        if (capacidadMaxima < 5 || capacidadMaxima > 30) {
            throw new IllegalArgumentException("Capacidad debe ser entre 5 y 30 niños");
        }
        this.capacidadMaxima = capacidadMaxima;
    }

    public void setNivelEducativo(String nivelEducativo) {
        String[] nivelesValidos = {"Lactantes", "Párvulos", "Pre-jardín"};
        boolean valido = false;
        for (String nivel : nivelesValidos) {
            if (nivel.equals(nivelEducativo)) {
                valido = true;
                break;
            }
        }
        if (!valido) {
            throw new IllegalArgumentException("Nivel educativo inválido");
        }
        this.nivelEducativo = nivelEducativo;
    }

    public void setAireAcondicionado(boolean aireAcondicionado) {
        this.aireAcondicionado = aireAcondicionado;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Método de negocio
    public boolean puedeAlbergar(int cantidadNinos) {
        return cantidadNinos <= capacidadMaxima && disponible;
    }

    public String getInformacionCompleta() {
        return String.format("Salón %s - %s (Capacidad: %d, Aire: %s, Disponible: %s)",
                codigo, nivelEducativo, capacidadMaxima,
                aireAcondicionado ? "Sí" : "No", disponible ? "Sí" : "No");
    }
}
