package com.org.memberservice.mcp;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;

@Aspect
@Component
@Slf4j
public class McpToolLoggingAspect {

    @Around("@annotation(mcpTool)")
    public Object logMcpToolCall(ProceedingJoinPoint joinPoint, McpTool mcpTool) throws Throwable {
        String toolName = mcpTool.name();
        String arguments = serializeArguments(joinPoint);
        long startedAt = System.nanoTime();

        log.info("MCP TOOL REQUEST tool={} args={}", toolName, arguments);

        try {
            Object result = joinPoint.proceed();
            long elapsedMs = (System.nanoTime() - startedAt) / 1_000_000;
            log.info("MCP TOOL RESPONSE tool={} elapsedMs={} result={}",
                    toolName, elapsedMs, serialize(result));
            return result;
        } catch (Throwable exception) {
            long elapsedMs = (System.nanoTime() - startedAt) / 1_000_000;
            log.error("MCP TOOL ERROR tool={} elapsedMs={} exception={} message={}",
                    toolName, elapsedMs, exception.getClass().getName(), exception.getMessage(), exception);
            throw exception;
        }
    }

    private String serializeArguments(ProceedingJoinPoint joinPoint) {
        var signature = (org.aspectj.lang.reflect.MethodSignature) joinPoint.getSignature();
        var parameterNames = signature.getParameterNames();
        var arguments = joinPoint.getArgs();
        var values = new LinkedHashMap<String, Object>();
        for (int i = 0; i < arguments.length; i++) {
            String name = parameterNames != null && parameterNames.length > i
                    ? parameterNames[i] : "arg" + i;
            values.put(name, arguments[i]);
        }
        return serialize(values);
    }

    private String serialize(Object value) {
        return String.valueOf(value);
    }
}
