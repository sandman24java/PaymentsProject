package com.example.exceptions.base;

/**
 * Data transfer object representing an error response.
 * Contains information about the error such as code, message, and path,
 * along with optional additional data.
 *
 * @param code The unique error code.
 * @param message   The error message.
     Additional data related to the error (optional).
 */

public record BaseErrorResponseDTO(String code, String message) {
}

