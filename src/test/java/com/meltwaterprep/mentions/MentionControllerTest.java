package com.meltwaterprep.mentions;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.meltwaterprep.mentions.controller.MentionController;
import com.meltwaterprep.mentions.dto.CreateMentionRequest;
import com.meltwaterprep.mentions.exception.GlobalExceptionHandler;
import com.meltwaterprep.mentions.model.Mention;
import com.meltwaterprep.mentions.service.MentionService;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/** Web-layer slice test with a mocked service — fast, needs no MySQL/Mongo/Kafka. */
@WebMvcTest(MentionController.class)
@Import(GlobalExceptionHandler.class)
class MentionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MentionService mentionService;

    @Test
    void ingestReturns201() throws Exception {
        Mention mention = new Mention("Meltwater", "TechCrunch", "great launch", Instant.now());
        mention.setId("abc123");
        when(mentionService.ingest(any(CreateMentionRequest.class))).thenReturn(mention);

        mockMvc.perform(post("/api/mentions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"brand":"Meltwater","sourceName":"TechCrunch","content":"great launch"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("abc123"))
                .andExpect(jsonPath("$.brand").value("Meltwater"));
    }

    @Test
    void ingestWithBlankBrandReturns400() throws Exception {
        mockMvc.perform(post("/api/mentions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"brand":"","sourceName":"TechCrunch","content":"hi"}
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void countReturnsValue() throws Exception {
        when(mentionService.countForBrand("Meltwater")).thenReturn(42L);

        mockMvc.perform(get("/api/mentions/count").param("brand", "Meltwater"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(42));
    }
}
