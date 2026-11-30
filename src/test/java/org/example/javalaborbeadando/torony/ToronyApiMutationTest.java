package org.example.javalaborbeadando.torony;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ToronyApiMutationTest {
    @Autowired private MockMvc mockMvc;
    @Autowired private JdbcTemplate jdbc;
    @Autowired private PasswordEncoder encoder;

    @BeforeEach
    void setup() {
        jdbc.update("DELETE FROM torony");
        jdbc.update("DELETE FROM helyszin");
        jdbc.update("DELETE FROM megye");
        jdbc.update("DELETE FROM users");
        jdbc.update("INSERT INTO megye (id, nev, regio) VALUES (15, 'Vas', 'Nyugat')");
        jdbc.update("INSERT INTO helyszin (id, nev, megyeid) VALUES (4, 'Vép', 15)");
        jdbc.update("INSERT INTO users (username, password, role) VALUES (?, ?, ?)",
                "admin", encoder.encode("password123"), "ADMIN");
        jdbc.update("INSERT INTO users (username, password, role) VALUES (?, ?, ?)",
                "elek", encoder.encode("password123"), "USER");
    }

    @Test
    void adminCanCreateUpdateAndDeleteUnderContextPath() throws Exception {
        String create = "{\"darab\":2,\"teljesitmeny\":2000,\"kezdev\":2010,\"helyszinId\":4}";
        String update = "{\"darab\":3,\"teljesitmeny\":3000,\"kezdev\":2011,\"helyszinId\":4}";
        mockMvc.perform(post("/abc123/api/tornyok").contextPath("/abc123")
                        .with(httpBasic("admin", "password123"))
                        .contentType(MediaType.APPLICATION_JSON).content(create))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", matchesPattern(".*/abc123/api/tornyok/[0-9]+")))
                .andExpect(jsonPath("$.darab").value(2));
        Integer id = jdbc.queryForObject("SELECT id FROM torony", Integer.class);
        mockMvc.perform(put("/api/tornyok/" + id).with(httpBasic("admin", "password123"))
                        .contentType(MediaType.APPLICATION_JSON).content(update))
                .andExpect(status().isOk()).andExpect(jsonPath("$.darab").value(3));
        mockMvc.perform(get("/api/tornyok/" + id))
                .andExpect(status().isOk()).andExpect(jsonPath("$.teljesitmeny").value(3000));
        mockMvc.perform(delete("/api/tornyok/" + id).with(httpBasic("admin", "password123")))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/tornyok/" + id)).andExpect(status().isNotFound());
    }

    @Test
    void writesRequireAdminAndValidateData() throws Exception {
        String valid = "{\"darab\":2,\"teljesitmeny\":2000,\"kezdev\":2010,\"helyszinId\":4}";
        mockMvc.perform(post("/api/tornyok").contentType(MediaType.APPLICATION_JSON).content(valid))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(post("/api/tornyok").with(httpBasic("elek", "password123"))
                        .contentType(MediaType.APPLICATION_JSON).content(valid))
                .andExpect(status().isForbidden());
        mockMvc.perform(delete("/api/tornyok/1").with(httpBasic("elek", "password123")))
                .andExpect(status().isForbidden());
        mockMvc.perform(put("/api/tornyok/1").with(httpBasic("elek", "password123"))
                        .contentType(MediaType.APPLICATION_JSON).content(valid))
                .andExpect(status().isForbidden());
        mockMvc.perform(post("/api/tornyok").with(httpBasic("admin", "password123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"darab\":0,\"teljesitmeny\":2000,\"kezdev\":2010,\"helyszinId\":4}"))
                .andExpect(status().isBadRequest());
        mockMvc.perform(post("/api/tornyok").with(httpBasic("admin", "password123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"darab\":2,\"teljesitmeny\":2000,\"kezdev\":2010,\"helyszinId\":999}"))
                .andExpect(status().isNotFound());
        mockMvc.perform(put("/api/tornyok/999").with(httpBasic("admin", "password123"))
                        .contentType(MediaType.APPLICATION_JSON).content(valid))
                .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/tornyok/999").with(httpBasic("admin", "password123")))
                .andExpect(status().isNotFound());
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM torony", Integer.class)).isZero();
    }

    @Test
    void browserSessionDoesNotAuthenticateStatelessApiWrites() throws Exception {
        var login = mockMvc.perform(post("/login").with(csrf())
                        .param("username", "admin").param("password", "password123"))
                .andExpect(status().is3xxRedirection()).andReturn();
        MockHttpSession session = (MockHttpSession) login.getRequest().getSession(false);
        assertThat(session).isNotNull();
        mockMvc.perform(delete("/api/tornyok/1").session(session))
                .andExpect(status().isUnauthorized());
    }
}
