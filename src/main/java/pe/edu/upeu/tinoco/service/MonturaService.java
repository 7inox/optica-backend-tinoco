package pe.edu.upeu.tinoco.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.tinoco.dto.*;
import pe.edu.upeu.tinoco.entity.*;
import pe.edu.upeu.tinoco.exception.*;
import pe.edu.upeu.tinoco.mapper.MonturaMapper;
import pe.edu.upeu.tinoco.repository.*;
@Service @RequiredArgsConstructor @Slf4j @Transactional(readOnly=true)
public class MonturaService {
    private final MonturaRepository monturas;
    private final LineaRepository lineas;
    private final MonturaMapper mapper;
    private Montura entidad(Long id) {
        return monturas.findById(id).orElseThrow(()->new NoEncontradoException("Montura no encontrada: "+id));
    }
    private Linea lineaActiva(Long id) {
        Linea c=lineas.findById(id).orElseThrow(()->new NoEncontradoException("Línea no encontrada: "+id));
        if(!c.isActivo()) throw new ConflictoException("La línea "+c.getNombre()+" está inactiva");
        return c;
    }
    public MonturaResponse obtener(Long id) { return mapper.respuesta(entidad(id)); }
    public List<MonturaResponse> listar(Long lineaId) { return monturas.listarPorLinea(lineaId).stream().map(mapper::respuesta).toList(); }
    @Transactional
    public MonturaResponse registrar(MonturaRequest r) {
        if(monturas.existsByCodigo(r.codigo())) throw new ConflictoException("Ya existe una montura con el código "+r.codigo());
        Linea c=lineaActiva(r.lineaId());
        Montura p=new Montura(); mapper.actualizar(p,r,c);
        p=monturas.saveAndFlush(p);
        log.info("Montura registrada: id={}, código={}",p.getId(),p.getCodigo());
        return mapper.respuesta(p);
    }
    @Transactional
    public MonturaResponse editar(Long id,MonturaRequest r) {
        Montura p=entidad(id);
        if(monturas.existsByCodigoAndIdNot(r.codigo(),id)) throw new ConflictoException("Ya existe una montura con el código "+r.codigo());
        mapper.actualizar(p,r,lineaActiva(r.lineaId()));
        monturas.saveAndFlush(p);
        log.info("Montura editada: id={}, código={}",p.getId(),p.getCodigo());
        return mapper.respuesta(p);
    }

    public List<MonturaResponse> stockBajo(int minimo) {
        if(minimo<1 || minimo>100) throw new SolicitudInvalidaException("El mínimo debe estar entre 1 y 100");
        return monturas.stockBajo(minimo).stream().map(mapper::respuesta).toList();
    }
    @Transactional
    public void darDeBaja(Long id) {
        Montura p=entidad(id);
        if(p.getStock()>0) throw new ConflictoException("No se puede dar de baja "+p.getModelo()+": aún tiene "+p.getStock()+" unidades");
        p.setActivo(false); monturas.saveAndFlush(p);
    }

}
