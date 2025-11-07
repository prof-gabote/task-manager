/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import java.time.LocalDate;
import java.util.Arrays;
import model.Project;
import model.Task;

/**
 *
 * @author Gabote
 */
public class DataSeeder {
    
    public static Project backendApi = new Project(1, "Backend API – Soporte", null);

    public static void seed() {
        
        // ===== PROYECTO 1: Backend API – Soporte (5 tareas) =====
        Task b1 = new Task(
                "Diseñar endpoints de autenticación (login/refresh)",
                LocalDate.of(2025, 11, 7),
                LocalDate.of(2025, 11, 10),
                1, // alta
                false
        );
        Task b2 = new Task(
                "Implementar validaciones de payload y DTOs",
                LocalDate.of(2025, 11, 9),
                LocalDate.of(2025, 11, 12),
                2,
                false
        );
        Task b3 = new Task(
                "Configurar manejo de errores global (ControllerAdvice)",
                LocalDate.of(2025, 11, 10),
                LocalDate.of(2025, 11, 13),
                3,
                false
        );
        Task b4 = new Task(
                "Pruebas con Postman y colección de ejemplos",
                LocalDate.of(2025, 11, 12),
                LocalDate.of(2025, 11, 15),
                3,
                false
        );
        Task b5 = new Task(
                "Pipeline CI: build + tests + análisis estático",
                LocalDate.of(2025, 11, 14),
                LocalDate.of(2025, 11, 18),
                2,
                false
        );

        // Agregar al proyecto 1
        for (Task t : Arrays.asList(b1, b2, b3, b4, b5)) {
            backendApi.addTaks(t);
        }

        // ===== PROYECTO 2: App E-commerce (5 tareas) =====
        Task e1 = new Task(
                "Diseño UI: Home y catálogo (wireframes)",
                LocalDate.of(2025, 11, 7),
                LocalDate.of(2025, 11, 9),
                1,
                false
        );
        Task e2 = new Task(
                "Listado de productos con paginación y filtros",
                LocalDate.of(2025, 11, 9),
                LocalDate.of(2025, 11, 12),
                2,
                false
        );
        Task e3 = new Task(
                "Carrito: agregar/eliminar/actualizar cantidades",
                LocalDate.of(2025, 11, 10),
                LocalDate.of(2025, 11, 14),
                2,
                false
        );
        Task e4 = new Task(
                "Checkout: resumen y cálculo de envío",
                LocalDate.of(2025, 11, 13),
                LocalDate.of(2025, 11, 17),
                1,
                false
        );
        Task e5 = new Task(
                "Integración de pasarela de pago (sandbox)",
                LocalDate.of(2025, 11, 16),
                LocalDate.of(2025, 11, 20),
                1,
                false
        );

        // Agregar al proyecto 2
        for (Task t : Arrays.asList(e1, e2, e3, e4, e5)) {
        }
        
    }
}
