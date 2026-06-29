package servicios;

import excepciones.ClienteNoEncontradoException;
import excepciones.GimnasioException;
import modelos.Cliente;
import modelos.Coach;
import modelos.Rutina;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GimnasioService {

    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Coach> coaches = new ArrayList<>();

    public GimnasioService() {
        cargarDatosPredefinidos();
    }

    // ─── DATOS QUEMADOS ────────────────────────────────────────────────────────

    private void cargarDatosPredefinidos() {
        // Coaches
        coaches.add(new Coach("1712345678", "Marco", "Rodríguez",
                "Hipertrofia y Fuerza", "0987654321", "marco.coach@avanzegym.ec",
                "Lun-Vie: 06:00-14:00"));
        coaches.add(new Coach("1798765432", "Valeria", "Torres",
                "Crossfit y Cardio", "0976543210", "valeria.coach@avanzegym.ec",
                "Lun-Sáb: 14:00-22:00"));
        coaches.add(new Coach("1756789012", "Sebastián", "Morales",
                "Nutrición Deportiva y Pérdida de Peso", "0965432109", "sebastian.coach@avanzegym.ec",
                "Mar-Dom: 08:00-16:00"));

        // Clientes PREMIUM
        Rutina premium = RutinaFactory.crearRutinaPremium();
        Rutina basica  = RutinaFactory.crearRutinaBasica();

        Cliente c1 = new Cliente("1701234567", "Andrés", "Suárez",
                25, 82.5, 178.0, "0991234567", "andres.suarez@gmail.com",
                Cliente.TipoMembresia.PREMIUM);
        c1.setRutinaAsignada(premium);
        clientes.add(c1);

        Cliente c2 = new Cliente("1709876543", "Gabriela", "Peña",
                30, 62.0, 165.0, "0982345678", "gabriela.pena@hotmail.com",
                Cliente.TipoMembresia.PREMIUM);
        c2.setRutinaAsignada(premium);
        c2.usarPaseGratis();  // ya usó 1 pase
        clientes.add(c2);

        // Clientes BÁSICA
        Cliente c3 = new Cliente("1723456789", "Diego", "Lema",
                22, 70.0, 175.0, "0973456789", "diego.lema@gmail.com",
                Cliente.TipoMembresia.BASICA);
        c3.setRutinaAsignada(basica);
        clientes.add(c3);

        Cliente c4 = new Cliente("1734567890", "Camila", "Vargas",
                27, 55.0, 160.0, "0964567890", "camila.vargas@yahoo.com",
                Cliente.TipoMembresia.BASICA);
        c4.setRutinaAsignada(basica);
        clientes.add(c4);

        Cliente c5 = new Cliente("1745678901", "Luis", "Castro",
                35, 90.0, 180.0, "0955678901", "luis.castro@empresa.com",
                Cliente.TipoMembresia.BASICA);
        c5.setRutinaAsignada(basica);
        clientes.add(c5);
    }

    // ─── CLIENTES ─────────────────────────────────────────────────────────────

    public void registrarCliente(Cliente cliente) throws GimnasioException {
        boolean existe = clientes.stream()
                .anyMatch(c -> c.getCedula().equals(cliente.getCedula()));
        if (existe) {
            throw new GimnasioException(
                    "Ya existe un cliente registrado con la cédula: " + cliente.getCedula(), "C002");
        }
        Rutina rutina = cliente.esPremium()
                ? RutinaFactory.crearRutinaPremium()
                : RutinaFactory.crearRutinaBasica();
        cliente.setRutinaAsignada(rutina);
        clientes.add(cliente);
    }

    public Cliente buscarClientePorCedula(String cedula) throws ClienteNoEncontradoException {
        return clientes.stream()
                .filter(c -> c.getCedula().equals(cedula))
                .findFirst()
                .orElseThrow(() -> new ClienteNoEncontradoException(cedula));
    }

    public List<Cliente> obtenerTodosLosClientes() {
        return new ArrayList<>(clientes);
    }

    public void actualizarPesoCliente(String cedula, double nuevoPeso) throws ClienteNoEncontradoException {
        Cliente c = buscarClientePorCedula(cedula);
        c.setPeso(nuevoPeso);
    }

    public void asignarRutinaPersonalizada(String cedula, Rutina rutina)
            throws ClienteNoEncontradoException {
        Cliente c = buscarClientePorCedula(cedula);
        c.setRutinaAsignada(rutina);
    }

    // ─── COACHES ──────────────────────────────────────────────────────────────

    public List<Coach> obtenerTodosLosCoaches() {
        return new ArrayList<>(coaches);
    }

    // ─── BENEFICIOS PREMIUM ───────────────────────────────────────────────────

    public void usarPaseGratis(String cedula) throws Exception {
        Cliente c = buscarClientePorCedula(cedula);
        if (!c.esPremium()) {
            throw new excepciones.MembresiaException("Solo los miembros PREMIUM tienen pases gratis.");
        }
        if (!c.usarPaseGratis()) {
            throw new excepciones.BeneficioAgotadoException("Pases Gratis");
        }
    }

    public void usarPreEntreno(String cedula) throws Exception {
        Cliente c = buscarClientePorCedula(cedula);
        if (!c.esPremium()) {
            throw new excepciones.MembresiaException("Solo los miembros PREMIUM tienen pre-entrenos gratis.");
        }
        if (!c.usarPreEntreno()) {
            throw new excepciones.BeneficioAgotadoException("Pre-Entrenos Gratis");
        }
    }
}
