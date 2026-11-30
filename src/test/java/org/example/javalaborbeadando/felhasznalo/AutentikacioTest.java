package org.example.javalaborbeadando.felhasznalo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:auth;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.open-in-view=false"
})
@AutoConfigureMockMvc
class AutentikacioTest {
    @Autowired private MockMvc mockMvc;
    @Autowired private JdbcTemplate jdbc;
    @Autowired private PasswordEncoder encoder;

    @BeforeEach
    void clearUsers() {
        jdbc.update("DELETE FROM users");
    }

    @Test
    void registrationLoginAndLogout() throws Exception {
        mockMvc.perform(get("/abc123/register").contextPath("/abc123"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("/abc123/register")));
        mockMvc.perform(post("/abc123/register").contextPath("/abc123").with(csrf())
                        .param("username", "elek").param("password", "password123").param("szerepkor", "ADMIN"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/abc123/login?registered"));
        mockMvc.perform(get("/abc123/login").contextPath("/abc123").param("registered", ""))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Sikeres regisztráció")));
        String hash = jdbc.queryForObject("SELECT password FROM users WHERE username = 'elek'", String.class);
        assertThat(hash).isNotEqualTo("password123");
        assertThat(encoder.matches("password123", hash)).isTrue();
        assertThat(jdbc.queryForObject("SELECT role FROM users WHERE username = 'elek'", String.class)).isEqualTo("USER");

        var result = mockMvc.perform(formLogin().user("elek").password("password123"))
                .andExpect(authenticated().withUsername("elek").withRoles("USER"))
                .andReturn();
        var session = (org.springframework.mock.web.MockHttpSession) result.getRequest().getSession(false);
        mockMvc.perform(get("/").session(session))
                .andExpect(content().string(containsString("Kijelentkezés")));
        mockMvc.perform(post("/logout").session(session).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(unauthenticated());
        mockMvc.perform(formLogin().user("elek").password("rosszjelszo"))
                .andExpect(unauthenticated());
    }

    @Test
    void invalidAndDuplicateRegistrationsAreRejected() throws Exception {
        mockMvc.perform(post("/register").with(csrf()).param("username", "ADMIN").param("password", "short"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("A felhasználónév 3")))
                .andExpect(content().string(containsString("A jelszó 8")));
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM users", Integer.class)).isZero();
        jdbc.update("INSERT INTO users (username, password, role) VALUES (?, ?, ?)", "elek", encoder.encode("password123"), "USER");
        mockMvc.perform(post("/register").with(csrf()).param("username", "elek").param("password", "password123"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Ez a felhasználónév már foglalt.")))
                .andExpect(content().string(org.hamcrest.Matchers.not(containsString("value=\"password123\""))));
        mockMvc.perform(post("/register").param("username", "masik").param("password", "password123"))
                .andExpect(status().isForbidden());
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM users", Integer.class)).isEqualTo(1);
    }

    @Test
    void storedAdminRoleIsRecognized() throws Exception {
        jdbc.update("INSERT INTO users (username, password, role) VALUES (?, ?, ?)", "admin", encoder.encode("password123"), "ADMIN");
        mockMvc.perform(post("/abc123/login").contextPath("/abc123").with(csrf())
                        .param("username", "admin").param("password", "password123"))
                .andExpect(authenticated().withRoles("ADMIN"))
                .andExpect(redirectedUrl("/abc123/admin"));
    }

    @Test
    void profileIsProtectedAndDisplaysTheLoggedInUser() throws Exception {
        mockMvc.perform(get("/abc123/user").contextPath("/abc123"))
                .andExpect(status().is3xxRedirection());
        mockMvc.perform(get("/abc123/user").contextPath("/abc123")
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("elek").roles("USER")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("elek")))
                .andExpect(content().string(containsString("/abc123/logout")));
    }

    @Test
    void loginRedirectsToProfileUnderContextPath() throws Exception {
        jdbc.update("INSERT INTO users (username, password, role) VALUES (?, ?, ?)",
                "elek", encoder.encode("password123"), "USER");
        var savedRequest = mockMvc.perform(get("/abc123/uzenetek").contextPath("/abc123"))
                .andExpect(status().is3xxRedirection())
                .andReturn();
        MockHttpSession session = (MockHttpSession) savedRequest.getRequest().getSession(false);
        assertThat(session).isNotNull();

        mockMvc.perform(post("/abc123/login").contextPath("/abc123").session(session).with(csrf())
                        .param("username", "elek").param("password", "password123"))
                .andExpect(authenticated().withRoles("USER"))
                .andExpect(redirectedUrl("/abc123/user"));
    }

    @Test
    void directLoginReturnsToProfile() throws Exception {
        jdbc.update("INSERT INTO users (username, password, role) VALUES (?, ?, ?)",
                "elek", encoder.encode("password123"), "USER");
        mockMvc.perform(post("/abc123/login").contextPath("/abc123").with(csrf())
                        .param("username", "elek").param("password", "password123"))
                .andExpect(authenticated().withRoles("USER"))
                .andExpect(redirectedUrl("/abc123/user"));
    }

    @Test
    void savedAdminRequestDoesNotGrantAdminAccess() throws Exception {
        jdbc.update("INSERT INTO users (username, password, role) VALUES (?, ?, ?)",
                "elek", encoder.encode("password123"), "USER");
        var savedRequest = mockMvc.perform(get("/admin"))
                .andExpect(status().is3xxRedirection()).andReturn();
        MockHttpSession session = (MockHttpSession) savedRequest.getRequest().getSession(false);
        assertThat(session).isNotNull();
        var login = mockMvc.perform(post("/login").session(session).with(csrf())
                        .param("username", "elek").param("password", "password123"))
                .andExpect(authenticated().withRoles("USER"))
                .andExpect(redirectedUrl("/user")).andReturn();
        MockHttpSession authenticatedSession = (MockHttpSession) login.getRequest().getSession(false);
        mockMvc.perform(get("/admin").session(authenticatedSession).param("continue", ""))
                .andExpect(status().isForbidden());
    }
}
