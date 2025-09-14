package com.example.SpringLogging.services;

import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class UtilityService {

    @Autowired
    private Tracer tracer;

    public  void MathCalculation()
    {

        // Create a new child span
        Span newSpan = tracer.nextSpan().name("utility-math-calculation").start();

        try (Tracer.SpanInScope ws = tracer.withSpan(newSpan)) {

            // Add custom tags to span
            newSpan.tag("transactionId", newSpan.context().traceId());
            newSpan.tag("spanId", newSpan.context().spanId());
            System.out.println("transaction at UtilityService TraceId = " + newSpan.context().traceId() +
                    ", SpanId = " + newSpan.context().spanId());

            // Simulate work
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            newSpan.end(); // Must end span to send it to Zipkin
        }

    }
}
