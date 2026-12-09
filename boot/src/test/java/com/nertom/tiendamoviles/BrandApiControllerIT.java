package com.nertom.tiendamoviles;

import static com.atlassian.oai.validator.mockmvc.OpenApiValidationMatchers.openApi;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@DisplayName("API REST: marcas (integración)")
public class BrandApiControllerIT {

    private static final String API_KEY_HEADER = "X-API-Key";
    private static final String API_KEY = "test-key";
    private static final String OPENAPI_SPEC = "openapi/openapi.yml";

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("GET /brands sin API key devuelve 401")
    void getBrands_sinApiKey_401() throws Exception {
        this.mockMvc.perform(get("/brands")).andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("GET /brands devuelve las 8 marcas del seed")
    void getBrandList_seed_200() throws Exception {
        this.mockMvc
                .perform(get("/brands").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(8))
                .andExpect(jsonPath("$[0].acronym").exists())
                .andExpect(jsonPath("$[0].active").value(true))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @Transactional
    @DisplayName("POST /brands crea la marca activa y con el acrónimo en mayúsculas")
    void createBrand_ok_201() throws Exception {
        this.mockMvc
                .perform(post("/brands")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.brandBody("nok", "Nokia")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.acronym").value("NOK"))
                .andExpect(jsonPath("$.name").value("Nokia"))
                .andExpect(jsonPath("$.active").value(true))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("POST /brands con un acrónimo que ya existe devuelve 409")
    void createBrand_acronimoRepetido_409() throws Exception {
        this.mockMvc
                .perform(post("/brands")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.brandBody("SMG", "Samsung Nueva")))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value(409))
                .andExpect(jsonPath("$.message").value("La marca ya existe en el listado: SMG"))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("POST /brands con un nombre que ya existe devuelve 409")
    void createBrand_nombreRepetido_409() throws Exception {
        this.mockMvc
                .perform(post("/brands")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.brandBody("SAM", "samsung")))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value(409))
                .andExpect(jsonPath("$.message").value("La marca ya existe en el listado: samsung"))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("POST /brands con un acrónimo que no son 3 letras devuelve 400")
    void createBrand_acronimoNoValido_400() throws Exception {
        this.mockMvc
                .perform(post("/brands")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.brandBody("SM4G", "Prueba")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value(containsString("acronym")));
    }

    @Test
    @DisplayName("POST /brands con el nombre en blanco devuelve 400")
    void createBrand_nombreEnBlanco_400() throws Exception {
        this.mockMvc
                .perform(post("/brands")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.brandBody("PRB", "   ")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value(containsString("name")));
    }

    private String brandBody(final String acronym, final String name) {
        return """
            { "acronym": "%s", "name": "%s" }
            """.formatted(acronym, name);
    }
}
