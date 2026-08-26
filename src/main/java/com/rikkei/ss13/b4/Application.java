package com.rikkei.ss13.b4;

import com.rikkei.ss13.b4.service.ResilientMcpToolService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

@SpringBootApplication
public class Application implements CommandLineRunner {

    private final ResilientMcpToolService resilientService;

    public Application(ResilientMcpToolService resilientService) {
        this.resilientService = resilientService;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=================================================");
        System.out.println("   MULTI-SERVER FALLBACK & RESILIENCE - BÀI 4 (SS13)");
        System.out.println("=================================================");

        System.out.println("\n--- SCENARIO 1: Normal Execution on Primary Server ---");
        Map<String, Object> r1 = resilientService.executeMultiServerToolCall("postgresMcpClient", "RKX-20260825-1001", false);
        System.out.println(r1);

        System.out.println("\n--- SCENARIO 2: Primary Crash -> Fallback to FileSystem Server ---");
        Map<String, Object> r2 = resilientService.executeMultiServerToolCall("postgresMcpClient", "RKX-20260825-1001", true);
        System.out.println(r2);

        System.out.println("=================================================");
    }
}
