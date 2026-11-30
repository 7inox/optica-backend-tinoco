package pe.edu.upeu.tinoco.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.tinoco.dto.*;
import pe.edu.upeu.tinoco.entity.*;
@Component
public class MonturaMapper {
    public void actualizar(Montura p, MonturaRequest r, Linea c) {
        p.setCodigo(r.codigo()); p.setModelo(r.modelo()); p.setMaterial(r.material());
        p.setPrecio(r.precio()); p.setStock(r.stock()); p.setLinea(c);
    }
    public MonturaResponse respuesta(Montura p) {
        return new MonturaResponse(p.getId(),p.getCodigo(),p.getModelo(),p.getMaterial(),
            p.getPrecio(),p.getStock(),p.isActivo(),p.getLinea().getId(),p.getLinea().getNombre());
    }
}
