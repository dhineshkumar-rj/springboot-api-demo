package com.example.apikeydemo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "security.api-key")
public class ApiKeyProperties {

    /**
     * Header that carries the API key. Default "x-api-key".
     */
    private String headerName = "x-api-key";

    /**
     * Allowed API keys. Put 1+ values here or via env variables.
     */
    private List<String> keys = List.of();

    /**
     * Ant-style paths to exclude from API-key auth.
     */
    private List<String> excludePaths = List.of("/actuator/health");

    public String getHeaderName() { return headerName; }
    public void setHeaderName(String headerName) { this.headerName = headerName; }

    public List<String> getKeys() { return keys; }
    public void setKeys(List<String> keys) { this.keys = keys; }

    public List<String> getExcludePaths() { return excludePaths; }
    public void setExcludePaths(List<String> excludePaths) { this.excludePaths = excludePaths; }
}
