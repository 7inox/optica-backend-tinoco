package pe.edu.upeu.tinoco.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import org.springframework.web.ErrorResponse;
import pe.edu.upeu.tinoco.dto.ApiError;
@RestControllerAdvice @Slf4j
public class GlobalExceptionHandler {
    private ResponseEntity<ApiError> error(int status,String mensaje,Map<String,String> campos,HttpServletRequest r) {
        if(status>=400 && status<500) log.warn("HTTP {} {}: {}",status,r.getRequestURI(),mensaje);
        return ResponseEntity.status(status).body(new ApiError(LocalDateTime.now(),status,mensaje,r.getRequestURI(),campos));
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> validacion(MethodArgumentNotValidException ex,HttpServletRequest r) {
        Map<String,String> campos=new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(e->campos.putIfAbsent(e.getField(),e.getDefaultMessage()));
        return error(400,"Revisa los campos del formulario",campos,r);
    }
    @ExceptionHandler(NoEncontradoException.class)
    public ResponseEntity<ApiError> noEncontrado(NoEncontradoException e,HttpServletRequest r) { return error(404,e.getMessage(),null,r); }
    @ExceptionHandler(ConflictoException.class)
    public ResponseEntity<ApiError> conflicto(ConflictoException e,HttpServletRequest r) { return error(409,e.getMessage(),null,r); }
    @ExceptionHandler(SolicitudInvalidaException.class)
    public ResponseEntity<ApiError> solicitud(SolicitudInvalidaException e,HttpServletRequest r) { return error(400,e.getMessage(),Map.of("minimo",e.getMessage()),r); }
    @ExceptionHandler({MethodArgumentTypeMismatchException.class,HttpMessageNotReadableException.class,ConstraintViolationException.class})
    public ResponseEntity<ApiError> formato(Exception e,HttpServletRequest r) {
        return error(400,"Solicitud inválida: revisa los tipos de datos y los valores enviados",Map.of("solicitud","Formato o valor no válido"),r);
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiError> integridad(DataIntegrityViolationException e,HttpServletRequest r) {
        return error(409,"Los datos entran en conflicto con un registro o una restricción existente",null,r);
    }
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ApiError> ruta(NoResourceFoundException e,HttpServletRequest r) { return error(404,"Ruta no encontrada",null,r); }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> inesperado(Exception e,HttpServletRequest r) {
        if(e instanceof ErrorResponse er && er.getStatusCode().is4xxClientError())
            return error(er.getStatusCode().value(),"La solicitud no se puede procesar",null,r);
        log.error("Error interno en {}",r.getRequestURI(),e);
        return error(500,"Ocurrió un error interno. Intenta nuevamente.",null,r);
    }
}
