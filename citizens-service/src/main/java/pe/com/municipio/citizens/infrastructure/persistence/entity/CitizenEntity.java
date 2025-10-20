package pe.com.municipio.citizens.infrastructure.persistence.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Table("citizens")
public class CitizenEntity {
    @Id
    public UUID id;
    public String dni;
    public String nombre;
    public String apellido;
}