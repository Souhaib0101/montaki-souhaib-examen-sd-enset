package net.montaki.chatbotservice.web;

import jakarta.servlet.http.HttpSession;
import net.montaki.chatbotservice.agents.BankAssistant;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ChatController {
    private final BankAssistant assistant;

    public ChatController(BankAssistant assistant) {
        this.assistant = assistant;
    }

    public record Question(String message) {}
    public record Answer(String answer) {}

    @PostMapping("/chat")
    public Answer chat(@RequestBody Question question, HttpSession session) {
        if (question.message() == null || question.message().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La question est vide.");
        }
        return new Answer(assistant.answer(session.getId(), question.message().strip()));
    }
}
