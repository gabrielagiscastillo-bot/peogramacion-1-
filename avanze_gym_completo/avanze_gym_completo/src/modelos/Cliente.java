package modelos;

import java.time.LocalDate;

public class Cliente {
    private String cedula;
    private String nombre;
    private String apellido;
    private int edad;
    private double peso;         // kg
    private double altura;       // cm
    private String telefono;
    private String correo;
    private TipoMembresia membresia;
    private LocalDate fechaInscripcion;
    private Rutina rutinaAsignada;

    // Beneficios Premium
    private int pasesGratisDisponibles;      // 3 pases para 3 personas
    private int pasesGratisUsados;
    private int preEntrenosGratisDisponibles; // 4 pre-entrenos gratis
    private int preEntrenosGratisUsados;

    public enum TipoMembresia {
        BASICA, PREMIUM
    }

    public Cliente(String cedula, String nombre, String apellido, int edad,
                   double peso, double altura, String telefono, String correo,
                   TipoMembresia membresia) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.peso = peso;
        this.altura = altura;
        this.telefono = telefono;
        this.correo = correo;
        this.membresia = membresia;
        this.fechaInscripcion = LocalDate.now();

        if (membresia == TipoMembresia.PREMIUM) {
            this.pasesGratisDisponibles = 3;
            this.preEntrenosGratisDisponibles = 4;
        } else {
            this.pasesGratisDisponibles = 0;
            this.preEntrenosGratisDisponibles = 0;
        }
        this.pasesGratisUsados = 0;
        this.preEntrenosGratisUsados = 0;
    }

    // Getters
    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getNombreCompleto() { return nombre + " " + apellido; }
    public int getEdad() { return edad; }
    public double getPeso() { return peso; }
    public double getAltura() { return altura; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public TipoMembresia getMembresia() { return membresia; }
    public LocalDate getFechaInscripcion() { return fechaInscripcion; }
    public Rutina getRutinaAsignada() { return rutinaAsignada; }
    public int getPasesGratisDisponibles() { return pasesGratisDisponibles; }
    public int getPasesGratisUsados() { return pasesGratisUsados; }
    public int getPreEntrenosGratisDisponibles() { return preEntrenosGratisDisponibles; }
    public int getPreEntrenosGratisUsados() { return preEntrenosGratisUsados; }

    // Setters
    public void setPeso(double peso) { this.peso = peso; }
    public void setRutinaAsignada(Rutina rutina) { this.rutinaAsignada = rutina; }

    public boolean esPremium() {
        return membresia == TipoMembresia.PREMIUM;
    }

    public double getIMC() {
        double alturaM = altura / 100.0;
        return peso / (alturaM * alturaM);
    }

    public boolean usarPaseGratis() {
        if (pasesGratisDisponibles > 0) {
            pasesGratisDisponibles--;
            pasesGratisUsados++;
            return true;
        }
        return false;
    }

    public boolean usarPreEntreno() {
        if (preEntrenosGratisDisponibles > 0) {
            preEntrenosGratisDisponibles--;
            preEntrenosGratisUsados++;
            return true;
        }
        return false;
    }

    public void mostrarPerfil() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.printf("║  👤 PERFIL DEL CLIENTE                                   ║%n");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.printf("║  Nombre:       %-42s ║%n", getNombreCompleto());
        System.out.printf("║  Cédula:       %-42s ║%n", cedula);
        System.out.printf("║  Edad:         %-42s ║%n", edad + " años");
        System.out.printf("║  Peso:         %-42s ║%n", String.format("%.1f kg", peso));
        System.out.printf("║  Altura:       %-42s ║%n", String.format("%.0f cm", altura));
        System.out.printf("║  IMC:          %-42s ║%n", String.format("%.2f - %s", getIMC(), clasificarIMC()));
        System.out.printf("║  Teléfono:     %-42s ║%n", telefono);
        System.out.printf("║  Correo:       %-42s ║%n", correo);
        System.out.printf("║  Membresía:    %-42s ║%n", membresia == TipoMembresia.PREMIUM ? " PREMIUM" : " BÁSICA");
        System.out.printf("║  Inscripción:  %-42s ║%n", fechaInscripcion.toString());
        if (esPremium()) {
            System.out.println("╠══════════════════════════════════════════════════════════╣");
            System.out.printf("║      Pases gratis:   %d/%d usados %-21s ║%n",
                    pasesGratisUsados, pasesGratisUsados + pasesGratisDisponibles,
                    pasesGratisDisponibles == 0 ? "(AGOTADOS)" : "(" + pasesGratisDisponibles + " disponibles)");
            System.out.printf("║    Pre-entrenos:   %d/%d usados %-21s ║%n",
                    preEntrenosGratisUsados, preEntrenosGratisUsados + preEntrenosGratisDisponibles,
                    preEntrenosGratisDisponibles == 0 ? "(AGOTADOS)" : "(" + preEntrenosGratisDisponibles + " disponibles)");
        }
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }

    private String clasificarIMC() {
        double imc = getIMC();
        if (imc < 18.5) return "Bajo peso";
        else if (imc < 25.0) return "Normal";
        else if (imc < 30.0) return "Sobrepeso";
        else return "Obesidad";
    }
}
