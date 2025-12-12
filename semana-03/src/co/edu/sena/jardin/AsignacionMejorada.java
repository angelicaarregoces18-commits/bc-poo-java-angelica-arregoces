package co.edu.sena.jardin;

public class AsignacionMejorada {
    private NiñoMejorado niño;
    private MaestroMejorado maestro;
    private SalonMejorado salon;
    private String horario;

    // Constructor completo
    public AsignacionMejorada(NiñoMejorado niño, MaestroMejorado maestro, SalonMejorado salon, String horario) {
        setNiño(niño);
        setMaestro(maestro);
        setSalon(salon);
        setHorario(horario);
    }

    // Constructor sin horario (por defecto "Matutino")
    public AsignacionMejorada(NiñoMejorado niño, MaestroMejorado maestro, SalonMejorado salon) {
        this(niño, maestro, salon, "Matutino");
    }

    // Getters
    public NiñoMejorado getNiño() {
        return niño;
    }

    public MaestroMejorado getMaestro() {
        return maestro;
    }

    public SalonMejorado getSalon() {
        return salon;
    }

    public String getHorario() {
        return horario;
    }

    // Setters con validación
    public void setNiño(NiñoMejorado niño) {
        if (niño == null) {
            throw new IllegalArgumentException("El niño no puede ser nulo");
        }
        this.niño = niño;
    }

    public void setMaestro(MaestroMejorado maestro) {
        if (maestro == null) {
            throw new IllegalArgumentException("El maestro no puede ser nulo");
        }
        this.maestro = maestro;
    }

    public void setSalon(SalonMejorado salon) {
        if (salon == null) {
            throw new IllegalArgumentException("El salón no puede ser nulo");
        }
        this.salon = salon;
    }

    public void setHorario(String horario) {
        String[] horariosValidos = {"Matutino", "Vespertino", "Completo"};
        for (String h : horariosValidos) {
            if (h.equals(horario)) {
                this.horario = horario;
                return;
            }
        }
        throw new IllegalArgumentException("Horario no válido. Use: Matutino, Vespertino o Completo");
    }

    // Método de negocio
    public boolean validarAsignacion() {
        // Verificar que el niño esté activo
        if (!niño.isActivo()) {
            return false;
        }

        // Verificar que el salón esté disponible
        if (!salon.isDisponible()) {
            return false;
        }

        // Verificar que el horario sea válido para el niño (ejemplo: niños pequeños no en vespertino)
        if (niño.getEdad() < 3 && horario.equals("Vespertino")) {
            return false;
        }

        return true;
    }

    // Método privado auxiliar
    private boolean esAsignacionCompleta() {
        return horario.equals("Completo");
    }

    // Método público
    public String obtenerResumen() {
        return String.format("Asignación: %s con %s en %s (%s)",
                niño.getNombre(),
                maestro.getNombre(),
                salon.getCodigo(),
                horario);
    }
}