package hr.algebra.controller;

import hr.algebra.dto.PolaznikDTO;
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
class PolaznikControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAll() throws Exception {
        mockMvc.perform(get("/api/polaznici"))
                .andExpect(status().isOk());
    }

    @Test
    void testCreateAndGetById() throws Exception {
        PolaznikDTO dto = new PolaznikDTO();
        dto.setIme("TestIme");
        dto.setPrezime("TestPrezime");
        String json = objectMapper.writeValueAsString(dto);
        String response = mockMvc.perform(post("/api/polaznici")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        PolaznikDTO created = objectMapper.readValue(response, PolaznikDTO.class);
        mockMvc.perform(get("/api/polaznici/" + created.getPolaznikID()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ime").value("TestIme"));
    }

    @Test
    void testUpdate() throws Exception {
        PolaznikDTO dto = new PolaznikDTO();
        dto.setIme("UpdateIme");
        dto.setPrezime("UpdatePrezime");
        String json = objectMapper.writeValueAsString(dto);
        String response = mockMvc.perform(post("/api/polaznici")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andReturn().getResponse().getContentAsString();
        PolaznikDTO created = objectMapper.readValue(response, PolaznikDTO.class);
        created.setIme("NovoIme");
        String updateJson = objectMapper.writeValueAsString(created);
        mockMvc.perform(put("/api/polaznici/" + created.getPolaznikID())
                .contentType(MediaType.APPLICATION_JSON)
                .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ime").value("NovoIme"));
    }

    @Test
    void testDelete() throws Exception {
        PolaznikDTO dto = new PolaznikDTO();
        dto.setIme("DeleteIme");
        dto.setPrezime("DeletePrezime");
        String json = objectMapper.writeValueAsString(dto);
        String response = mockMvc.perform(post("/api/polaznici")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andReturn().getResponse().getContentAsString();
        PolaznikDTO created = objectMapper.readValue(response, PolaznikDTO.class);
        mockMvc.perform(delete("/api/polaznici/" + created.getPolaznikID()))
                .andExpect(status().isNoContent());
    }
}
