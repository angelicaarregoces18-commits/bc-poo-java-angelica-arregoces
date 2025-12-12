package co.edu.sena.jardin;

public class Asignacion {
    private Nino nino;
    private Maestros maestro;
    private Salon salon;
    private String horario;

    public Asignacion(Nino nino, Maestros maestro, Salon salon, String horario) {
        this.nino = nino;
        this.maestro = maestro;
        this.salon = salon;
        this.horario = horario;
    }

    public String getResumenAsignacion() {
        return nino.getNombre() + " asignado a " + maestro.getNombre() +
                " en " + salon.getInformacionSalon() + " - Turno: " + horario;
    }

    public boolean validarAsignacion() {
        return salon.puedeAlbergar(1);
    }

    // Getters y setters
    public Nino getNino() { return nino; }
    public void setNino(Nino nino) { this.nino = nino; }
    public Maestros getMaestro() { return maestro; }
    public void setMaestro(Maestros maestro) { this.maestro = maestro; }
    public Salon getSalon() { return salon; }
    public void setSalon(Salon salon) { this.salon = salon; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
}