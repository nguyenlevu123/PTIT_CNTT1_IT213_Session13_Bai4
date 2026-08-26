package com.rikkei.ss13.b4;

import com.rikkei.ss13.b4.service.ResilientMcpToolService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class ResilientMcpToolServiceTest {

    @Autowired
    private ResilientMcpToolService resilientService;

    @Test
    @DisplayName("ResilientMcpToolService correctly falls back to secondary server when primary fails")
    void testExecuteMultiServerToolCallFallback() {
        Map<String, Object> normalRes = resilientService.executeMultiServerToolCall("postgresMcpClient", "RKX-1001", false);
        assertEquals("SUCCESS", normalRes.get("status"));
        assertEquals("postgresMcpClient", normalRes.get("resolvedBy"));

        Map<String, Object> fallbackRes = resilientService.executeMultiServerToolCall("postgresMcpClient", "RKX-1001", true);
        assertEquals("SUCCESS_VIA_FALLBACK", fallbackRes.get("status"));
        assertEquals("filesystemMcpClient", fallbackRes.get("resolvedBy"));
    }
}
