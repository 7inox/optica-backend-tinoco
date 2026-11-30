package pe.edu.upeu.tinoco.service;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.math.BigDecimal;
import java.util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pe.edu.upeu.tinoco.dto.MonturaRequest;
import pe.edu.upeu.tinoco.entity.*;
import pe.edu.upeu.tinoco.exception.*;
import pe.edu.upeu.tinoco.mapper.MonturaMapper;
import pe.edu.upeu.tinoco.repository.*;
class MonturaServiceTest {
    MonturaRepository monturas;
    LineaRepository lineas;
    MonturaService service;
    Linea linea;
    Montura p;
    MonturaRequest request;
    @BeforeEach void preparar(){
        monturas=mock(MonturaRepository.class);lineas=mock(LineaRepository.class);
        service=new MonturaService(monturas,lineas,new MonturaMapper());
        linea=new Linea();linea.setId(2L);linea.setNombre("Clásica");linea.setActivo(true);
        p=new Montura();p.setId(8L);p.setCodigo("PRA-001");p.setModelo("Montura QA");p.setStock(0);p.setLinea(linea);
        request=new MonturaRequest("PRA-001","Montura QA",Material.METAL,new BigDecimal("25.50"),0,2L);
    }
    @Test void rn1ImpideCodigoDuplicadoAlRegistrar(){
        when(monturas.existsByCodigo("PRA-001")).thenReturn(true);
        assertThrows(ConflictoException.class,()->service.registrar(request));
        verify(monturas,never()).saveAndFlush(any());
    }
    @Test void edicionPermiteConservarCodigoPropio(){
        when(monturas.findById(8L)).thenReturn(Optional.of(p));
        when(lineas.findById(2L)).thenReturn(Optional.of(linea));
        assertEquals("PRA-001",service.editar(8L,request).codigo());
        verify(monturas).existsByCodigoAndIdNot("PRA-001",8L);
        verify(monturas).saveAndFlush(p);
    }
    @Test void rn1ImpideCodigoAjenoAlEditar(){
        when(monturas.findById(8L)).thenReturn(Optional.of(p));
        when(monturas.existsByCodigoAndIdNot("PRA-001",8L)).thenReturn(true);
        assertThrows(ConflictoException.class,()->service.editar(8L,request));
    }
    @Test void rn2RechazaLineaInactiva(){
        linea.setActivo(false);when(lineas.findById(2L)).thenReturn(Optional.of(linea));
        assertThrows(ConflictoException.class,()->service.registrar(request));
    }
    @Test void lineaInexistenteRespondeNoEncontrado(){
        assertThrows(NoEncontradoException.class,()->service.registrar(request));
    }
    @Test void rn2TambienSeAplicaAlEditar(){
        when(monturas.findById(8L)).thenReturn(Optional.of(p));
        linea.setActivo(false);when(lineas.findById(2L)).thenReturn(Optional.of(linea));
        assertThrows(ConflictoException.class,()->service.editar(8L,request));
    }
    @Test void rn3ImpideBajaConStock(){
        p.setStock(5);when(monturas.findById(8L)).thenReturn(Optional.of(p));
        var ex=assertThrows(ConflictoException.class,()->service.darDeBaja(8L));
        assertEquals("No se puede dar de baja Montura QA: aún tiene 5 unidades",ex.getMessage());
        assertTrue(p.isActivo());verify(monturas,never()).delete(any());
    }
    @Test void bajaSinStockEsLogica(){
        when(monturas.findById(8L)).thenReturn(Optional.of(p));
        service.darDeBaja(8L);assertFalse(p.isActivo());
        verify(monturas).saveAndFlush(p);verify(monturas,never()).delete(any());
    }
    @Test void rn4RechazaFueraDeRango(){
        assertThrows(SolicitudInvalidaException.class,()->service.stockBajo(0));
        assertThrows(SolicitudInvalidaException.class,()->service.stockBajo(101));
        verify(monturas,never()).stockBajo(anyInt());
    }
    @Test void rn4AceptaAmbosLimites(){
        when(monturas.stockBajo(1)).thenReturn(List.of());when(monturas.stockBajo(100)).thenReturn(List.of());
        assertTrue(service.stockBajo(1).isEmpty());assertTrue(service.stockBajo(100).isEmpty());
    }
    @Test void monturaInexistente(){assertThrows(NoEncontradoException.class,()->service.obtener(99L));}
}
