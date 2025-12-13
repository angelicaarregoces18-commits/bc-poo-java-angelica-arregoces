package co.edu.sena.jardin.semana05;

import java.util.ArrayList;

public class SistemaJardin {
    private ArrayList<NinoHerencia> ninos;
    private ArrayList<MaestroHerencia> maestros;

    public SistemaJardin() {
        ninos = new ArrayList<>();
        maestros = new ArrayList<>();
    }

    // Cambiado a buscarNinoPorNombre
    public NinoHerencia buscarNinoPorNombre(String nombreExacto) {
        for (NinoHerencia nino : ninos) {
            if (nino.getNombre().equalsIgnoreCase(nombreExacto)) {
                return nino;
            }
        }
        return null;
    }

    // Cambiado a buscarNinosPorEdad
    public ArrayList<NinoHerencia> buscarNinosPorEdad(int edadMinima, int edadMaxima) {
        ArrayList<NinoHerencia> resultado = new ArrayList<>();
        for (NinoHerencia nino : ninos) {
            if (nino.getEdad() >= edadMinima && nino.getEdad() <= edadMaxima) {
                resultado.add(nino);
            }
        }
        return resultado;
    }

    // Cambiado a buscarMaestrosPorEspecialidad
    public ArrayList<MaestroHerencia> buscarMaestrosPorEspecialidad(String especialidad) {
        ArrayList<MaestroHerencia> resultado = new ArrayList<>();
        for (MaestroHerencia maestro : maestros) {
            if (maestro.getEspecialidad().equalsIgnoreCase(especialidad)) {
                resultado.add(maestro);
            }
        }
        return resultado;
    }

    public void agregarNino(NinoHerencia nino) {
        ninos.add(nino);
    }

    public void agregarMaestro(MaestroHerencia maestro) {
        maestros.add(maestro);
    }

    public ArrayList<NinoHerencia> getNinos() {
        return ninos;
    }

    public ArrayList<MaestroHerencia> getMaestros() {
        return maestros;
    }
}