package com.rikkei.ss13.b4.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ResilientMcpToolService {

    private static final Logger log = LoggerFactory.getLogger(ResilientMcpToolService.class);

    public Map<String, Object> executeMultiServerToolCall(String targetServer, String query, boolean simulatePrimaryFailure) {
        log.info("[MULTI-SERVER ROUTER] Attempting tool call on primary server '{}' with query '{}'...", targetServer, query);

        if (simulatePrimaryFailure) {
            log.warn("[PRIMARY SERVER CRASH DETECTED] Primary server '{}' failed to respond! Activating Fallback Router...", targetServer);
            return executeFallbackToolCall(targetServer, query);
        }

        log.info("[PRIMARY SERVER SUCCESS] Executed successfully on '{}'", targetServer);
        return Map.of(
                "status", "SUCCESS",
                "resolvedBy", targetServer,
                "data", "Primary result for query: " + query
        );
    }

    private Map<String, Object> executeFallbackToolCall(String failedServer, String query) {
        String fallbackServer = failedServer.equalsIgnoreCase("postgresMcpClient")
                ? "filesystemMcpClient"
                : "secondaryBackupMcpClient";

        log.info("[FALLBACK ROUTER ACTIVE] Redirecting tool call query to secondary server '{}'...", fallbackServer);
        return Map.of(
                "status", "SUCCESS_VIA_FALLBACK",
                "originalServer", failedServer,
                "resolvedBy", fallbackServer,
                "notice", "Primary MCP Server was down. Result served from local file cache.",
                "data", "Cached fallback data for query: " + query
        );
    }
}
