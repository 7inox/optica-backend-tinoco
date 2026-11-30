package pe.edu.upeu.tinoco.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
@Entity @Table(name="monturas") @Getter @Setter
public class Montura {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="linea_id", nullable=false)
    private Linea linea;
    @Column(nullable=false, unique=true, length=15)
    private String codigo;
    @Column(nullable=false, length=100)
    private String modelo;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=15)
    private Material material;
    @Column(nullable=false, precision=10, scale=2)
    private BigDecimal precio;
    @Column(nullable=false, precision=10, scale=0)
    private Integer stock;
    @Column(nullable=false)
    private boolean activo = true;
}
