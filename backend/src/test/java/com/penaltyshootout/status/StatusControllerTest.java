package com.penaltyshootout.status;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatusControllerTest {

    @Test
    void reportsWhichServerAnswered() {
        var controller = new StatusController("server-a");

        var status = controller.status();

        assertEquals("ok", status.status());
        assertEquals("server-a", status.serverId());
    }
}
