package com.penaltyshootout.status;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Says which server answered. With one server this is only a smoke test; in Phase 3
 * it shows Nginx spreading requests across several servers.
 */
@RestController
public class StatusController {

    private final String serverId;

    public StatusController(@Value("${game.server-id}") String serverId) {
        this.serverId = serverId;
    }

    @GetMapping("/api/status")
    public ServerStatus status() {
        return new ServerStatus("ok", serverId);
    }

    public record ServerStatus(String status, String serverId) {
    }
}
