package pe.edu.upeu.tinoco.exception;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;

class GlobalExceptionHandlerTest {
    @Test void error500NoExponeDetallesInternos() {
        var request=mock(HttpServletRequest.class);
        when(request.getRequestURI()).thenReturn("/api/v1/monturas");
        var response=new GlobalExceptionHandler().inesperado(
            new RuntimeException("detalle interno que no debe viajar al cliente"),request);
        assertEquals(500,response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("Ocurrió un error interno. Intenta nuevamente.",response.getBody().mensaje());
        assertEquals("/api/v1/monturas",response.getBody().ruta());
        assertNull(response.getBody().campos());
    }
    @Test void conflictoMantieneMensajeDeLaRegla() {
        var request=mock(HttpServletRequest.class);
        when(request.getRequestURI()).thenReturn("/api/v1/monturas/4");
        var response=new GlobalExceptionHandler().conflicto(new ConflictoException("Regla RN3"),request);
        assertEquals(409,response.getStatusCode().value());
        assertEquals("Regla RN3",response.getBody().mensaje());
    }
}
