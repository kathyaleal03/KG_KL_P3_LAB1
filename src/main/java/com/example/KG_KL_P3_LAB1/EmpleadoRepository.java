package com.example.KG_KL_P3_LAB1;



import com.example.KG_KL_P3_LAB1.modelos.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    // 2. Filtro de búsqueda: Filtrar por puesto
    List<Empleado> findByPuesto(String puesto);

    // 2. Filtro de búsqueda: Filtrar por estado
    List<Empleado> findByEstado(String estado);

    // 2. Filtro de búsqueda: Filtrar por salario >
    List<Empleado> findBySalarioGreaterThan(Double salario);

    // 2. Filtro de búsqueda: Filtrar por salario <
    List<Empleado> findBySalarioLessThan(Double salario);

    // 3. Estadística: Contar por puesto
    @Query("SELECT e.puesto, COUNT(e) FROM Empleado e GROUP BY e.puesto")
    List<Object[]> countEmpleadosByPuesto();

    // 3. Estadística: Contar por estado
    @Query("SELECT e.estado, COUNT(e) FROM Empleado e GROUP BY e.estado")
    List<Object[]> countEmpleadosByEstado();

    // 3. Estadística: Promedio de salarios
    @Query("SELECT AVG(e.salario) FROM Empleado e")
    Double getPromedioSalarios();
}