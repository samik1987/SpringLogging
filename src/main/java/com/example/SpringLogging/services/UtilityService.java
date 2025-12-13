package com.example.SpringLogging.services;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Random;

@Service
public class UtilityService {

    @Autowired
    private Tracer tracer;

    @Autowired
    MeterRegistry registry;


    public  void MathCalculation()
    {
        Timer.Sample sample = Timer.start(registry);

        // Create a new child span
        Span newSpan = tracer.nextSpan().name("utility-math-calculation").start();

        try (Tracer.SpanInScope ws = tracer.withSpan(newSpan)) {

            // Add custom tags to span
            newSpan.tag("transactionId", newSpan.context().traceId());
            newSpan.tag("spanId", newSpan.context().spanId());
            System.out.println("transaction at UtilityService TraceId = " + newSpan.context().traceId() +
                    ", SpanId = " + newSpan.context().spanId());

            // Simulate work
            //Thread.sleep(50);
            Random random = new Random();
            int randomSeconds = random.nextInt(5) + 1; // 1 to 5 seconds
            System.out.println("Working for " + randomSeconds + " seconds...");
            Thread.sleep(randomSeconds * 1000L);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            newSpan.end(); // Must end span to send it to Zipkin
            sample.stop(registry.timer("calculation.processing.time"));
        }

    }
}
