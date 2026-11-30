package pe.edu.upeu.tinoco.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
@Entity @Table(name="lineas") @Getter @Setter
public class Linea {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, unique=true, length=60)
    private String nombre;
    @Column(nullable=false)
    private boolean activo;
}
