package br.com.gabxdev.controller;

import br.com.gabxdev.dto.LogGetResponse;
import br.com.gabxdev.service.BenchMarkService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
@Slf4j
@RequiredArgsConstructor
public class LogController {

    private final BenchMarkService service;

    @GetMapping
    public ResponseEntity<LogGetResponse> fdp(HttpServletRequest req) throws InterruptedException {
        log.error("Fdp tentando atacar, ip publico do fdp={}, ",
                req.getRemoteAddr()
        );

        return ResponseEntity.status(HttpStatus.OK).body(new LogGetResponse("Otario, eu sei seu ip public: " + req.getRemoteAddr(), 200));
    }

    @GetMapping("/log")
    public ResponseEntity<LogGetResponse> getLog(HttpServletRequest req) throws InterruptedException {
        var reqId = getRequestId(req);

        log.info("Recebendo um GET log, id={}, log ip={}, ",
                reqId,
                req.getRemoteAddr()
        );

        Thread.sleep((long) (Math.random() * 200));

        log.info("Requisição '{}' processada com sucesso", reqId);

        return ResponseEntity.ok(new LogGetResponse("Hello Datadog!", 200));
    }

    @GetMapping("/exception")
    public ResponseEntity<Void> thorwsException(HttpServletRequest req) throws InterruptedException {
        log.info("Lançando uma RuntimeException");

        throw new RuntimeException("Forçando Exception");
    }

    @GetMapping("/server-error")
    public ResponseEntity<LogGetResponse> serverError(HttpServletRequest req) throws InterruptedException {
        var reqId = getRequestId(req);

        log.info("Recebendo um GET server-error, id={}, log ip={}, ",
                reqId,
                req.getRemoteAddr()
        );

        Thread.sleep((long) (Math.random() * 200));

        log.error("Houver um error ao processar a requisição '{}", reqId);

        return ResponseEntity.internalServerError()
                .body(new LogGetResponse("Houver um error!", 500));
    }

    @GetMapping("/bench")
    public ResponseEntity<LogGetResponse> simularBench(HttpServletRequest req) throws InterruptedException {
        var reqId = getRequestId(req);

        log.info("Inicio execução benchmark, id={}, log ip={}, ",
                reqId,
                req.getRemoteAddr()
        );

        long start = System.currentTimeMillis();

        var result = service.simularStress();

        long end = System.currentTimeMillis();

        log.info("o benchmark da req id={} demorou {}ms", reqId, end - start);

        return ResponseEntity.ok(new LogGetResponse(String.format("Benchmark executado com sucesso, result=%s", result.toPlainString()), 200));
    }

    private String getRequestId(HttpServletRequest req) {
        return req.getHeader("X-Request-ID") != null ?
                req.getHeader("X-Request-ID") :
                java.util.UUID.randomUUID().toString();
    }
}
