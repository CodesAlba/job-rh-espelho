package br.gov.ba.alba.meter;

import io.micrometer.core.instrument.Counter;
import io.micrometer.prometheus.PrometheusConfig;
import io.micrometer.prometheus.PrometheusMeterRegistry;

public class MeterRegistry {

    public static void main(String[] args) {
        
        PrometheusMeterRegistry registry = new PrometheusMeterRegistry(PrometheusConfig.DEFAULT);
        
        Counter counter = registry.counter("nome_do_contador");
        counter.increment();

    }
    
}