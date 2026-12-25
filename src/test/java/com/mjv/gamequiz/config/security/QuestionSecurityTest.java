package com.mjv.gamequiz.config.security;

import com.mjv.gamequiz.controllers.QuestionController;
import com.mjv.gamequiz.repositories.UserRepository;
import com.mjv.gamequiz.services.QuestionService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(QuestionController.class)
@Import({SecurityConfiguration.class, SecurityFilter.class})
@DisplayName("Acesso às questões com gabarito")
public class QuestionSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private QuestionService questionService;

    @MockBean
    private TokenService tokenService;

    @MockBean
    private UserRepository userRepository;

    @Test
    @WithMockUser(roles = "USER")
    @DisplayName("Jogador não deve acessar questões com gabarito")
    void jogadorNaoDeveAcessarQuestoesComGabarito() throws Exception {
        mockMvc.perform(get("/question/theme/Cinema")).andExpect(status().isForbidden());
        mockMvc.perform(get("/question/findAllQuestions")).andExpect(status().isForbidden());
        mockMvc.perform(get("/question/1")).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("Admin deve acessar questões por tema")
    void adminDeveAcessarQuestoesPorTema() throws Exception {
        mockMvc.perform(get("/question/theme/Cinema")).andExpect(status().isOk());
    }

}
