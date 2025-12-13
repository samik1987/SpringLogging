package com.example.SpringLogging;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import io.micrometer.tracing.Tracer;
import com.example.SpringLogging.services.UtilityService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Random;


@RestController
public class HomeController {

    private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

    @Autowired
    private Tracer tracer;   // Sleuth’s Tracer

    @Autowired
    private UtilityService utilityService;

    @Autowired
    MeterRegistry registry;


    @GetMapping("/home")
    public String WelcomeHome() throws InterruptedException {
        Timer.Sample sample = Timer.start(registry);

        logger.info("My message from WebController trace id -{}", Math.random());
        logger.error("errorrrrrrrrrrrrrr....");
        // Get current traceId
        String traceId = tracer.currentSpan().context().traceId();
        String spanId = tracer.currentSpan().context().spanId();
        System.out.println("transaction at HomeController traceId : " + traceId+" and spanId: "+spanId);



        utilityService.MathCalculation();

        Random random = new Random();
        int randomSeconds = random.nextInt(2) + 1; // 1 to 5 seconds
        System.out.println("Working for " + randomSeconds + " seconds...");
        Thread.sleep(randomSeconds * 1000L);

        sample.stop(registry.timer("welcomecontroller.processing.time"));

        return  "Welcome to Samik's Home";
    }

    @GetMapping("/getdiv/{x}")
    public Integer GetDivision(@PathVariable int x)
    {
        return  6/x;
    }


    @PostMapping("/getarray")
    public int[] GetArray(@RequestBody int[] intput)
    {
        int[] resp = new int[3];

        for(int i=0; i< intput.length ; i++)
        {
            resp[i] = intput[i];
        }
        return  resp;
    }


}
