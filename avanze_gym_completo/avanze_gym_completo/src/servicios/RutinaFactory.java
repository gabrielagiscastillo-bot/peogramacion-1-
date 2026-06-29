package servicios;

import modelos.DiaRutina;
import modelos.Rutina;

public class RutinaFactory {

    public static Rutina crearRutinaPremium() {
        Rutina rutina = new Rutina(
                "ELITE TOTAL BODY",
                "Programa avanzado de hipertrofia y definición muscular",
                true
        );

        rutina.agregarDia(new DiaRutina("Lunes", "PIERNAS (Cuádriceps)", new String[]{
                "Sentadilla con barra: 4x12",
                "Prensa de piernas: 4x15",
                "Extensiones de cuádriceps: 3x15",
                "Zancadas con mancuernas: 3x12"
        }, 4, 12));

        rutina.agregarDia(new DiaRutina("Martes", "PECHO + TRÍCEPS", new String[]{
                "Press de banca plano: 4x10",
                "Press inclinado con mancuernas: 3x12",
                "Aperturas en polea: 3x15",
                "Fondos en paralelas: 3x12",
                "Extensión tríceps en polea: 3x15"
        }, 4, 10));

        rutina.agregarDia(new DiaRutina("Miércoles", "ESPALDA + BÍCEPS", new String[]{
                "Dominadas asistidas: 4x8",
                "Remo con barra: 4x10",
                "Jalón al pecho: 3x12",
                "Curl con barra: 3x12",
                "Curl martillo: 3x15"
        }, 4, 10));

        rutina.agregarDia(new DiaRutina("Jueves", "PIERNAS (Femorales/Glúteos)", new String[]{
                "Peso muerto rumano: 4x10",
                "Curl femoral acostado: 3x15",
                "Hip thrust: 4x12",
                "Sentadilla sumo: 3x15",
                "Pantorrillas de pie: 4x20"
        }, 4, 12));

        rutina.agregarDia(new DiaRutina("Viernes", "HOMBROS + ABDOMEN", new String[]{
                "Press militar con barra: 4x10",
                "Elevaciones laterales: 3x15",
                "Pájaros (deltoides posterior): 3x15",
                "Plancha: 3x60seg",
                "Crunch en polea: 3x20",
                "Russian twist con balón: 3x20"
        }, 4, 12));

        rutina.agregarDia(new DiaRutina("Sábado", "CARDIO + FUNCIONAL", new String[]{
                "Carrera en cinta 20 min (moderado)",
                "Burpees: 3x15",
                "Box jumps: 3x12",
                "Battle ropes: 3x30seg",
                "Saltos a la comba: 5min"
        }, 3, 15));

        rutina.agregarDia(new DiaRutina("Domingo", "DESCANSO ACTIVO", new String[]{
                "Stretching completo: 20 min",
                "Foam rolling: 15 min",
                "Caminata suave: 30 min (opcional)"
        }, 1, 1));

        rutina.setObjetivos2Meses(new String[]{
                "Reducción del 4-6% de grasa corporal",
                "Aumento de masa muscular magra (+2 a 3 kg estimado)",
                "Mejorar fuerza en sentadilla en un 20%",
                "Mejorar fuerza en press de banca en un 15%",
                "Mayor definición muscular visible en torso y piernas",
                "Aumento de resistencia cardiovascular",
                "Mejorar postura y estabilidad del core"
        });

        return rutina;
    }

    public static Rutina crearRutinaBasica() {
        Rutina rutina = new Rutina(
                "START FIT",
                "Rutina de iniciación para ponerse en forma",
                false
        );

        rutina.agregarDia(new DiaRutina("Lunes", "CUERPO COMPLETO A", new String[]{
                "Sentadilla con peso corporal: 3x15",
                "Flexiones de pecho: 3x10",
                "Remo con mancuerna: 3x12",
                "Plancha: 3x30seg"
        }, 3, 12));

        rutina.agregarDia(new DiaRutina("Martes", "CARDIO SUAVE", new String[]{
                "Caminata rápida 30 min",
                "Bicicleta estática 15 min",
                "Saltos de tijera: 3x20"
        }, 2, 20));

        rutina.agregarDia(new DiaRutina("Miércoles", "CUERPO COMPLETO B", new String[]{
                "Zancadas: 3x12 por pierna",
                "Fondos en banco: 3x10",
                "Jalón en polea (si hay): 3x12",
                "Crunch abdominal: 3x20"
        }, 3, 12));

        rutina.agregarDia(new DiaRutina("Jueves", "DESCANSO", new String[]{
                "Estiramiento general: 20 min",
                "Descanso activo"
        }, 1, 1));

        rutina.agregarDia(new DiaRutina("Viernes", "CUERPO COMPLETO C", new String[]{
                "Peso muerto con mancuernas: 3x12",
                "Press de hombros sentado: 3x12",
                "Curl de bíceps: 3x12",
                "Elevación de piernas: 3x15"
        }, 3, 12));

        rutina.agregarDia(new DiaRutina("Sábado", "CARDIO + CORE", new String[]{
                "Trote suave 20 min",
                "Plancha lateral: 3x20seg",
                "Puente de glúteos: 3x15",
                "Saltos de tijera: 3x15"
        }, 3, 15));

        rutina.agregarDia(new DiaRutina("Domingo", "DESCANSO TOTAL", new String[]{
                "Recuperación completa",
                "Hidratación y nutrición adecuada"
        }, 1, 1));

        rutina.setObjetivos2Meses(new String[]{
                "Establecer hábito de entrenamiento constante",
                "Mejora general de condición física",
                "Reducción leve de grasa corporal (1-2 kg)",
                "Aumento de energía y bienestar general",
                "Mejora de flexibilidad y movilidad"
        });

        return rutina;
    }
}
