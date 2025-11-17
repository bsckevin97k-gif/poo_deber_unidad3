package poo_unidad3kevinzaragocin;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class SorteoFutbol {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
			System.out.println("===== SORTEO DE PARTIDOS =====");
			System.out.println("Seleccione la etapa del torneo:");
			System.out.println("1. Octavos de final (16 equipos)");
			System.out.println("2. Cuartos de final (8 equipos)");
			System.out.println("3. Semifinales (4 equipos)");
			System.out.print("Ingrese una opción: ");

			int opcion = sc.nextInt();

			List<String> equipos = new ArrayList<>();

			switch (opcion) {
			    case 1:
			        equipos = cargarEquipos16();
			        System.out.println("\n--- OCTAVOS DE FINAL ---");
			        break;
			    case 2:
			        equipos = cargarEquipos8();
			        System.out.println("\n--- CUARTOS DE FINAL ---");
			        break;
			    case 3:
			        equipos = cargarEquipos4();
			        System.out.println("\n--- SEMIFINALES ---");
			        break;
			    default:
			        System.out.println("Opción inválida.");
			        return;
			}

			// Mezclar los equipos antes de iniciar la recursividad
			Collections.shuffle(equipos);

			System.out.println("Equipos cargados: " + equipos.size());
			System.out.println("Realizando sorteo...\n");

			// Llamada recursiva
			sortearRecursivo(equipos, 1);
		}
    }

    // Método recursivo para emparejar equipos
    public static void sortearRecursivo(List<String> equipos, int partido) {

        // Caso base: si no quedan equipos, terminó el sorteo
        if (equipos.size() == 0) {
            return;
        }

        // Toma los dos primeros equipos (ya mezclados aleatoriamente)
        String equipo1 = equipos.remove(0);
        String equipo2 = equipos.remove(0);

        System.out.println("Partido " + partido + ": " + equipo1 + " VS " + equipo2);

        // Llamada recursiva con el resto de equipos
        sortearRecursivo(equipos, partido + 1);
    }

    // Cargar 16 equipos
    public static List<String> cargarEquipos16() {
        List<String> list = new ArrayList<>();
        list.add("Barcelona");
        list.add("Real Madrid");
        list.add("Manchester City");
        list.add("Liverpool");
        list.add("PSG");
        list.add("Bayern Munich");
        list.add("Chelsea");
        list.add("Juventus");
        list.add("Inter de Milán");
        list.add("Milan");
        list.add("Atlético de Madrid");
        list.add("Benfica");
        list.add("Porto");
        list.add("Borussia Dortmund");
        list.add("Ajax");
        list.add("Napoli");
        return list;
    }

    // Cargar 8 equipos
    public static List<String> cargarEquipos8() {
        List<String> list = new ArrayList<>();
        list.add("Barcelona");
        list.add("Real Madrid");
        list.add("Liverpool");
        list.add("Bayern Munich");
        list.add("PSG");
        list.add("Chelsea");
        list.add("Juventus");
        list.add("Manchester City");
        return list;
    }

    // Cargar 4 equipos
    public static List<String> cargarEquipos4() {
        List<String> list = new ArrayList<>();
        list.add("Barcelona");
        list.add("Real Madrid");
        list.add("Liverpool");
        list.add("Bayern Munich");
        return list;
    }

}

