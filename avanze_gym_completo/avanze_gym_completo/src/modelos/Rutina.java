package modelos;

import java.util.ArrayList;
import java.util.List;

public class Rutina {
    private String nombre;
    private String descripcion;
    private boolean esPremium;
    private List<DiaRutina> dias;
    private String[] objetivos2Meses;

    public Rutina(String nombre, String descripcion, boolean esPremium) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.esPremium = esPremium;
        this.dias = new ArrayList<>();
    }

    public void agregarDia(DiaRutina dia) {
        dias.add(dia);
    }

    public void setObjetivos2Meses(String[] objetivos) {
        this.objetivos2Meses = objetivos;
    }

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public boolean isEsPremium() { return esPremium; }
    public List<DiaRutina> getDias() { return dias; }
    public String[] getObjetivos2Meses() { return objetivos2Meses; }

    public void mostrar() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.printf("║      RUTINA: %-44s ║%n", nombre);
        System.out.printf("║  %s%-56s ║%n", esPremium ? "  PREMIUM  " : "  BÁSICA   ", descripcion);
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  HORARIO SEMANAL                                         ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        for (DiaRutina dia : dias) {
            System.out.print(dia.toString());
        }
        if (objetivos2Meses != null) {
            System.out.println("\n    OBJETIVOS A 2 MESES:");
            for (String obj : objetivos2Meses) {
                System.out.println("      ✔ " + obj);
            }
        }
        System.out.println();
    }
}
