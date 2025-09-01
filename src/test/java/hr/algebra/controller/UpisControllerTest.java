package hr.algebra.controller;

import hr.algebra.dto.UpisDTO;
import hr.algebra.dto.PolaznikDTO;
import hr.algebra.dto.ProgramObrazovanjaDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class UpisControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    private Long createPolaznik() throws Exception {
        PolaznikDTO dto = new PolaznikDTO();
        dto.setIme("UpisIme");
        dto.setPrezime("UpisPrezime");
        String json = objectMapper.writeValueAsString(dto);
        String response = mockMvc.perform(post("/api/polaznici")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andReturn().getResponse().getContentAsString();
        return objectMapper.readValue(response, PolaznikDTO.class).getPolaznikID();
    }

    private Long createProgram() throws Exception {
        ProgramObrazovanjaDTO dto = new ProgramObrazovanjaDTO();
        dto.setNaziv("UpisProgram");
        dto.setCsvet("U1");
        String json = objectMapper.writeValueAsString(dto);
        String response = mockMvc.perform(post("/api/programi")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andReturn().getResponse().getContentAsString();
        return objectMapper.readValue(response, ProgramObrazovanjaDTO.class).getProgramObrazovanjaID();
    }

    @Test
    void testGetAll() throws Exception {
        mockMvc.perform(get("/api/upisi"))
                .andExpect(status().isOk());
    }

    @Test
    void testCreateAndGetById() throws Exception {
        Long polaznikId = createPolaznik();
        Long programId = createProgram();
        UpisDTO dto = new UpisDTO();
        dto.setIdPolaznik(polaznikId);
        dto.setIdProgramObrazovanja(programId);
        String json = objectMapper.writeValueAsString(dto);
        String response = mockMvc.perform(post("/api/upisi")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        UpisDTO created = objectMapper.readValue(response, UpisDTO.class);
        mockMvc.perform(get("/api/upisi/" + created.getUpisID()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idPolaznik").value(polaznikId));
    }

    @Test
    void testUpdate() throws Exception {
        Long polaznikId = createPolaznik();
        Long programId = createProgram();
        UpisDTO dto = new UpisDTO();
        dto.setIdPolaznik(polaznikId);
        dto.setIdProgramObrazovanja(programId);
        String json = objectMapper.writeValueAsString(dto);
        String response = mockMvc.perform(post("/api/upisi")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andReturn().getResponse().getContentAsString();
        UpisDTO created = objectMapper.readValue(response, UpisDTO.class);
        Long newPolaznikId = createPolaznik();
        created.setIdPolaznik(newPolaznikId);
        String updateJson = objectMapper.writeValueAsString(created);
        mockMvc.perform(put("/api/upisi/" + created.getUpisID())
                .contentType(MediaType.APPLICATION_JSON)
                .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idPolaznik").value(newPolaznikId));
    }

    @Test
    void testDelete() throws Exception {
        Long polaznikId = createPolaznik();
        Long programId = createProgram();
        UpisDTO dto = new UpisDTO();
        dto.setIdPolaznik(polaznikId);
        dto.setIdProgramObrazovanja(programId);
        String json = objectMapper.writeValueAsString(dto);
        String response = mockMvc.perform(post("/api/upisi")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andReturn().getResponse().getContentAsString();
        UpisDTO created = objectMapper.readValue(response, UpisDTO.class);
        mockMvc.perform(delete("/api/upisi/" + created.getUpisID()))
                .andExpect(status().isNoContent());
    }
}
