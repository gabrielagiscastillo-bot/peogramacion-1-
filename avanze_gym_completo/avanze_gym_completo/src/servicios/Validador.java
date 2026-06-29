package servicios;

import excepciones.ValidacionException;

public class Validador {

    public static String validarCedula(String cedula) throws ValidacionException {
        if (cedula == null || cedula.isBlank()) {
            throw new ValidacionException("Cédula", "no puede estar vacía");
        }
        String limpia = cedula.replaceAll("\\s", "");
        if (!limpia.matches("\\d{10}")) {
            throw new ValidacionException("Cédula", "debe tener exactamente 10 dígitos numéricos");
        }
        return limpia;
    }

    public static String validarNombre(String nombre, String campo) throws ValidacionException {
        if (nombre == null || nombre.isBlank()) {
            throw new ValidacionException(campo, "no puede estar vacío");
        }
        String limpio = nombre.trim();
        if (!limpio.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{2,40}")) {
            throw new ValidacionException(campo, "solo debe contener letras y tener entre 2 y 40 caracteres");
        }
        return limpio;
    }

    public static int validarEdad(String edadStr) throws ValidacionException {
        if (edadStr == null || edadStr.isBlank()) {
            throw new ValidacionException("Edad", "no puede estar vacía");
        }
        try {
            int edad = Integer.parseInt(edadStr.trim());
            if (edad < 14 || edad > 80) {
                throw new ValidacionException("Edad", "debe estar entre 14 y 80 años");
            }
            return edad;
        } catch (NumberFormatException e) {
            throw new ValidacionException("Edad", "debe ser un número entero válido");
        }
    }

    public static double validarPeso(String pesoStr) throws ValidacionException {
        if (pesoStr == null || pesoStr.isBlank()) {
            throw new ValidacionException("Peso", "no puede estar vacío");
        }
        try {
            double peso = Double.parseDouble(pesoStr.trim().replace(",", "."));
            if (peso < 30.0 || peso > 300.0) {
                throw new ValidacionException("Peso", "debe estar entre 30 y 300 kg");
            }
            return peso;
        } catch (NumberFormatException e) {
            throw new ValidacionException("Peso", "debe ser un número válido (ej: 75.5)");
        }
    }

    public static double validarAltura(String alturaStr) throws ValidacionException {
        if (alturaStr == null || alturaStr.isBlank()) {
            throw new ValidacionException("Altura", "no puede estar vacía");
        }
        try {
            double altura = Double.parseDouble(alturaStr.trim().replace(",", "."));
            if (altura < 100.0 || altura > 250.0) {
                throw new ValidacionException("Altura", "debe estar entre 100 y 250 cm");
            }
            return altura;
        } catch (NumberFormatException e) {
            throw new ValidacionException("Altura", "debe ser un número válido en cm (ej: 175)");
        }
    }

    public static String validarTelefono(String tel) throws ValidacionException {
        if (tel == null || tel.isBlank()) {
            throw new ValidacionException("Teléfono", "no puede estar vacío");
        }
        String limpio = tel.replaceAll("[\\s\\-]", "");
        if (!limpio.matches("0[0-9]{9}")) {
            throw new ValidacionException("Teléfono", "debe ser un número ecuatoriano válido de 10 dígitos (ej: 0999123456)");
        }
        return limpio;
    }

    public static String validarCorreo(String correo) throws ValidacionException {
        if (correo == null || correo.isBlank()) {
            throw new ValidacionException("Correo", "no puede estar vacío");
        }
        String limpio = correo.trim().toLowerCase();
        if (!limpio.matches("^[\\w._%+\\-]+@[\\w.\\-]+\\.[a-z]{2,}$")) {
            throw new ValidacionException("Correo", "formato inválido (ej: usuario@gmail.com)");
        }
        return limpio;
    }

    public static int validarOpcionMenu(String opcionStr, int min, int max) throws ValidacionException {
        if (opcionStr == null || opcionStr.isBlank()) {
            throw new ValidacionException("Opción", "no puede estar vacía");
        }
        try {
            int opcion = Integer.parseInt(opcionStr.trim());
            if (opcion < min || opcion > max) {
                throw new ValidacionException("Opción", "debe estar entre " + min + " y " + max);
            }
            return opcion;
        } catch (NumberFormatException e) {
            throw new ValidacionException("Opción", "debe ser un número entero válido");
        }
    }
}
