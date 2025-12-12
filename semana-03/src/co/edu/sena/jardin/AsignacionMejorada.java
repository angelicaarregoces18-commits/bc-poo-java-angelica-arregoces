package co.edu.sena.jardin;

import java.time.LocalDate;

public class AsignacionMejorada {
    // Atributos PRIVADOS
    private NiñoMejorado nino;
    private MaestroMejorado maestro;
    private SalonMejorado salon;
    private String horario;
    private LocalDate fechaAsignacion;
    private boolean activa;

    // Constructor PRINCIPAL
    public AsignacionMejorada(NiñoMejorado nino, MaestroMejorado maestro,
                              SalonMejorado salon, String horario) {
        setNino(nino);
        setMaestro(maestro);
        setSalon(salon);
        setHorario(horario);
        this.fechaAsignacion = LocalDate.now();
        this.activa = true;
    }

    // Constructor con fecha específica
    public AsignacionMejorada(NiñoMejorado nino, MaestroMejorado maestro,
                              SalonMejorado salon, String horario, LocalDate fecha) {
        this(nino, maestro, salon, horario);
        setFechaAsignacion(fecha);
    }

    // GETTERS
    public NiñoMejorado getNino() { return nino; }
    public MaestroMejorado getMaestro() { return maestro; }
    public SalonMejorado getSalon() { return salon; }
    public String getHorario() { return horario; }
    public LocalDate getFechaAsignacion() { return fechaAsignacion; }
    public boolean isActiva() { return activa; }

    // SETTERS con VALIDACIÓN
    public void setNino(NiñoMejorado nino) {
        if (nino == null) {
            throw new IllegalArgumentException("El niño no puede ser nulo");
        }
        if (!nino.isActivo()) {
            throw new IllegalArgumentException("El niño debe estar activo");
        }
        this.nino = nino;
    }

    public void setMaestro(MaestroMejorado maestro) {
        if (maestro == null) {
            throw new IllegalArgumentException("El maestro no puede ser nulo");
        }
        if (!maestro.isActivo()) {
            throw new IllegalArgumentException("El maestro debe estar activo");
        }
        if (!maestro.puedeAsignarMas()) {
            throw new IllegalStateException("El maestro no puede aceptar más niños");
        }
        this.maestro = maestro;
    }

    public void setSalon(SalonMejorado salon) {
        if (salon == null) {
            throw new IllegalArgumentException("El salón no puede ser nulo");
        }
        if (!salon.isDisponible()) {
            throw new IllegalStateException("El salón no está disponible");
        }
        this.salon = salon;
    }

    public void setHorario(String horario) {
        String[] horariosValidos = {"Matutino", "Vespertino", "Completo"};
        boolean valido = false;
        for (String h : horariosValidos) {
            if (h.equals(horario)) {
                valido = true;
                break;
            }
        }
        if (!valido) {
            throw new IllegalArgumentException("Horario inválido");
        }
        this.horario = horario;
    }

    public void setFechaAsignacion(LocalDate fechaAsignacion) {
        if (fechaAsignacion == null || fechaAsignacion.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Fecha inválida");
        }
        this.fechaAsignacion = fechaAsignacion;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    // Métodos de negocio
    public boolean validarAsignacion() {
        if (!activa) return false;
        if (!nino.isActivo()) return false;
        if (!maestro.isActivo()) return false;
        if (!salon.isDisponible()) return false;
        return salon.puedeAlbergar(1); // 1 niño en esta asignación
    }

    public int calcularDiasAsignacion() {
        return (int) java.time.temporal.ChronoUnit.DAYS.between(fechaAsignacion, LocalDate.now());
    }

    public String getResumen() {
        return String.format("Asignación: %s con %s en %s (%s) - Fecha: %s - %s",
                nino.getNombre(), maestro.getNombre(), salon.getCodigo(),
                horario, fechaAsignacion, activa ? "ACTIVA" : "INACTIVA");
    }

    public boolean esAsignacionReciente() {
        return calcularDiasAsignacion() <= 7; // Menos de una semana
    }
}