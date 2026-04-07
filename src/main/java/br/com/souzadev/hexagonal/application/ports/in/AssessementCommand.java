package br.com.souzadev.hexagonal.application.ports.in;

public record AssessementCommand(Integer identifier,
                                 String description) {
}
