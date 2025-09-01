package hr.algebra.controller;

import hr.algebra.dto.ProgramObrazovanjaDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class ProgramObrazovanjaControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAll() throws Exception {
        mockMvc.perform(get("/api/programi"))
                .andExpect(status().isOk());
    }

    @Test
    void testCreateAndGetById() throws Exception {
        ProgramObrazovanjaDTO dto = new ProgramObrazovanjaDTO();
        dto.setNaziv("TestProgram");
        dto.setCsvet("123");
        String json = objectMapper.writeValueAsString(dto);
        String response = mockMvc.perform(post("/api/programi")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        ProgramObrazovanjaDTO created = objectMapper.readValue(response, ProgramObrazovanjaDTO.class);
        mockMvc.perform(get("/api/programi/" + created.getProgramObrazovanjaID()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.naziv").value("TestProgram"));
    }

    @Test
    void testUpdate() throws Exception {
        ProgramObrazovanjaDTO dto = new ProgramObrazovanjaDTO();
        dto.setNaziv("UpdateProgram");
        dto.setCsvet("456");
        String json = objectMapper.writeValueAsString(dto);
        String response = mockMvc.perform(post("/api/programi")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andReturn().getResponse().getContentAsString();
        ProgramObrazovanjaDTO created = objectMapper.readValue(response, ProgramObrazovanjaDTO.class);
        created.setNaziv("NoviProgram");
        String updateJson = objectMapper.writeValueAsString(created);
        mockMvc.perform(put("/api/programi/" + created.getProgramObrazovanjaID())
                .contentType(MediaType.APPLICATION_JSON)
                .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.naziv").value("NoviProgram"));
    }

    @Test
    void testDelete() throws Exception {
        ProgramObrazovanjaDTO dto = new ProgramObrazovanjaDTO();
        dto.setNaziv("DeleteProgram");
        dto.setCsvet("789");
        String json = objectMapper.writeValueAsString(dto);
        String response = mockMvc.perform(post("/api/programi")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andReturn().getResponse().getContentAsString();
        ProgramObrazovanjaDTO created = objectMapper.readValue(response, ProgramObrazovanjaDTO.class);
        mockMvc.perform(delete("/api/programi/" + created.getProgramObrazovanjaID()))
                .andExpect(status().isNoContent());
    }
}
