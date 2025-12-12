package co.edu.sena.jardin;

public class SalonMejorado {
    private String codigo;
    private int capacidad;
    private String nivel;
    private boolean disponible;

    // Constructor completo
    public SalonMejorado(String codigo, int capacidad, String nivel, boolean disponible) {
        setCodigo(codigo);
        setCapacidad(capacidad);
        setNivel(nivel);
        setDisponible(disponible);
    }

    // Constructor sin disponibilidad (por defecto true)
    public SalonMejorado(String codigo, int capacidad, String nivel) {
        this(codigo, capacidad, nivel, true);
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public String getNivel() {
        return nivel;
    }

    public boolean isDisponible() {
        return disponible;
    }

    // Setters con validación
    public void setCodigo(String codigo) {
        if (codigo == null || !codigo.matches("[A-Z]-\\d{3}")) {
            throw new IllegalArgumentException("El código debe tener el formato A-001");
        }
        this.codigo = codigo;
    }

    public void setCapacidad(int capacidad) {
        if (capacidad < 5 || capacidad > 30) {
            throw new IllegalArgumentException("La capacidad debe estar entre 5 y 30");
        }
        this.capacidad = capacidad;
    }

    public void setNivel(String nivel) {
        String[] nivelesValidos = {"Lactantes", "Párvulos", "Pre-jardín"};
        for (String n : nivelesValidos) {
            if (n.equals(nivel)) {
                this.nivel = nivel;
                return;
            }
        }
        throw new IllegalArgumentException("Nivel no válido. Use: Lactantes, Párvulos o Pre-jardín");
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Método de negocio
    public boolean puedeAlbergar(int cantidadNiños) {
        return cantidadNiños <= capacidad;
    }

    // Método privado auxiliar
    private boolean esParaLactantes() {
        return nivel.equals("Lactantes");
    }

    // Método público
    public String obtenerRequisitos() {
        if (esParaLactantes()) {
            return "Este salón requiere cunas y cambiadores";
        } else {
            return "Este salón requiere mesas y sillas pequeñas";
        }
    }
}
