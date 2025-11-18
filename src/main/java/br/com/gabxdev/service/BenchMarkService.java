package br.com.gabxdev.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Slf4j
public class BenchMarkService {

    public BigDecimal simularStress() {
        var base = "";
        var v = new BigDecimal("0.03");

        for (int i = 0; i < 80000; i++) {
            base = base.concat(Long.toString(System.nanoTime()));
            v = v.add(v);
        }

        return v;
    }
}
