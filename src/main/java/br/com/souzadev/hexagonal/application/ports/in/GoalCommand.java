package br.com.souzadev.hexagonal.application.ports.in;

public record GoalCommand(Integer identifier,
                          String description) {
}
