package com.rikkei.phanvandat.hackathon_ai_de_002.security;

import java.time.Instant;

public record ApiErrorResponse(String error, String message, int status, String path, Instant timestamp) {
}
