package com.example.KG_KL_P3_LAB1.modelos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_empleado;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;

    @NotBlank(message = "El DUI es obligatorio")
    @Size(min = 9, max = 10, message = "El DUI debe tener 9 o 10 caracteres")
    private String dui;

    private String telefono;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Debe ser un formato de correo válido")
    private String correo;

    private String direccion;

    private LocalDate fechaContratacion;

    @NotBlank(message = "El puesto es obligatorio")
    private String puesto;

    @NotNull(message = "El salario es obligatorio")
    @PositiveOrZero(message = "El salario debe ser un valor positivo")
    private Double salario;

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "Activo|Inactivo", message = "El estado debe ser 'Activo' o 'Inactivo'")
    private String estado;
}