package de.javaland.buch.web;

import de.javaland.buch.domain.Kategorie;
import de.javaland.buch.service.BuchService;
import de.javaland.buch.web.dto.BuchResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BuchController.class)
class BuchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BuchService buchService;

    @Test
    void shouldReturnAllBuecher() throws Exception {
        BuchResponse buch = new BuchResponse(
                1L, "Das Parfum", "978-3-257-22800-7", 1985,
                Kategorie.ROMAN, 1L, "Patrick Süskind",
                LocalDateTime.now(), LocalDateTime.now()
        );
        when(buchService.findAll()).thenReturn(List.of(buch));

        mockMvc.perform(get("/api/buecher"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titel").value("Das Parfum"))
                .andExpect(jsonPath("$[0].autorName").value("Patrick Süskind"));
    }

    // TODO: Test für POST /api/buecher
    // TODO: Test für PUT /api/buecher/{id}
    // TODO: Test für DELETE /api/buecher/{id}
}
