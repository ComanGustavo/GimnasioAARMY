package com.gimnasio.gestion.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String telefono;
    
    @Column(name = "fecha_ingreso")
    private LocalDate fechaIngreso;

    private Double montoAPagar;

    @Column(columnDefinition = "TEXT")
    private String observaciones; // Para problemas de salud que mencionaste

    private Boolean cuotaAlDia;

    public Cliente() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }
    public Double getMontoAPagar() { return montoAPagar; }
    public void setMontoAPagar(Double montoAPagar) { this.montoAPagar = montoAPagar; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    public Boolean getCuotaAlDia() { return cuotaAlDia; }
    public void setCuotaAlDia(Boolean cuotaAlDia) { this.cuotaAlDia = cuotaAlDia; }
}