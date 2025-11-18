package br.com.gabxdev.controller;

import br.com.gabxdev.dto.LogGetResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<LogGetResponse> handlerException(final Exception ex, HttpServletRequest req) {

        log.error("Fdp tentando atacar, ip publico do fdp={}, ",
                req.getRemoteAddr(),
                ex
        );

        return ResponseEntity.status(HttpStatus.OK).body(new LogGetResponse("Otario, eu sei seu ip public: " + req.getRemoteAddr(), 200));
    }
}
