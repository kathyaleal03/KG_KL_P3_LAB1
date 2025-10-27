package com.example.KG_KL_P3_LAB1.controlador;



import com.example.KG_KL_P3_LAB1.modelos.Empleado;
import com.example.KG_KL_P3_LAB1.EmpleadoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoRestController {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    // ===============================================
    // 1. GESTIÓN DE EMPLEADOS (CRUD)
    // ===============================================

    // Registrar nuevo empleado (Validación automática por @Valid)
    @PostMapping
    public ResponseEntity<Empleado> crearEmpleado(@Valid @RequestBody Empleado empleado) {
        Empleado nuevoEmpleado = empleadoRepository.save(empleado);
        return new ResponseEntity<>(nuevoEmpleado, HttpStatus.CREATED);
    }

    // Listar todos los empleados
    @GetMapping
    public List<Empleado> obtenerTodos() {
        return empleadoRepository.findAll();
    }

    // Editar empleado
    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizarEmpleado(@PathVariable Long id, @Valid @RequestBody Empleado detallesEmpleado) {
        Optional<Empleado> empleadoOptional = empleadoRepository.findById(id);

        if (empleadoOptional.isPresent()) {
            Empleado empleado = empleadoOptional.get();
            // Asigna todos los campos del Request Body
            empleado.setNombre(detallesEmpleado.getNombre());
            empleado.setApellido(detallesEmpleado.getApellido());
            empleado.setDui(detallesEmpleado.getDui());
            // ... (resto de campos)
            empleado.setSalario(detallesEmpleado.getSalario());
            empleado.setEstado(detallesEmpleado.getEstado());

            return ResponseEntity.ok(empleadoRepository.save(empleado));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar empleado
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable Long id) {
        if (empleadoRepository.existsById(id)) {
            empleadoRepository.deleteById(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ===============================================
    // 2. FILTROS DE BÚSQUEDA
    // ===============================================

    // Endpoint unificado para filtros de puesto, estado y salario
    @GetMapping("/filtrar")
    public List<Empleado> filtrarEmpleados(
            @RequestParam(required = false) String puesto,
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) Double salarioMayorA,
            @RequestParam(required = false) Double salarioMenorA) {

        if (puesto != null) {
            return empleadoRepository.findByPuesto(puesto);
        } else if (estado != null) {
            return empleadoRepository.findByEstado(estado);
        } else if (salarioMayorA != null) {
            return empleadoRepository.findBySalarioGreaterThan(salarioMayorA);
        } else if (salarioMenorA != null) {
            return empleadoRepository.findBySalarioLessThan(salarioMenorA);
        }

        // Si no hay filtros, devuelve todos (o implementa una consulta más compleja si se necesitan combinar filtros)
        return empleadoRepository.findAll();
    }

    // ===============================================
    // 3. ESTADÍSTICAS
    // ===============================================

    @GetMapping("/estadisticas")
    public Map<String, Object> obtenerEstadisticas() {
        Map<String, Object> stats = new HashMap<>();

        List<Empleado> todosEmpleados = empleadoRepository.findAll();

        // 3.1 Cantidad total de empleados
        stats.put("totalEmpleados", todosEmpleados.size());

        // 3.2 Conteo por puesto
        stats.put("conteoPorPuesto", empleadoRepository.countEmpleadosByPuesto());

        // 3.3 Conteo por estado (Activos/Inactivos)
        stats.put("conteoPorEstado", empleadoRepository.countEmpleadosByEstado());

        // 3.4 Promedio de salarios
        stats.put("promedioSalarios", empleadoRepository.getPromedioSalarios());

        // 3.5 Antigüedad promedio del personal
        double totalDiasAntiguedad = todosEmpleados.stream()
                .mapToLong(e -> ChronoUnit.DAYS.between(e.getFechaContratacion(), LocalDate.now()))
                .sum();
        double antiguedadPromedioAnios = (todosEmpleados.size() > 0) ? (totalDiasAntiguedad / todosEmpleados.size()) / 365.25 : 0;
        stats.put("antiguedadPromedioAnios", String.format("%.2f", antiguedadPromedioAnios));


        return stats;
    }
}