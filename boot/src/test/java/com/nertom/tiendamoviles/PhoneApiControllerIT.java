package com.nertom.tiendamoviles;

import static com.atlassian.oai.validator.mockmvc.OpenApiValidationMatchers.openApi;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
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
@DisplayName("API REST: teléfonos (integración)")
public class PhoneApiControllerIT {

    private static final String API_KEY_HEADER = "X-API-Key";
    private static final String API_KEY = "test-key";
    private static final String OPENAPI_SPEC = "openapi/openapi.yml";

    private static final String COLORES = """
            [ { "name": "Negro", "hexCode": "#000000", "imageUrl": "http://prueba.com/negro.webp" },
              { "name": "Rojo", "hexCode": "#FF0000", "imageUrl": "http://prueba.com/rojo.webp" } ]
            """;

    private static final String ALMACENAMIENTOS = """
            [ { "capacity": "2 TB", "price": 1999 } ]
            """;

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("GET /phones sin API key devuelve 401")
    void getPhones_sinApiKey_401() throws Exception {
        this.mockMvc.perform(get("/phones")).andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("GET /phones sin filtros devuelve la primera página con los 20 teléfonos")
    void getPhones_sinFiltros_200() throws Exception {
        this.mockMvc
                .perform(get("/phones").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(20))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.size").value(20))
                .andExpect(jsonPath("$.totalElements").value(20))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("GET /phones con size mayor que 100 devuelve 400")
    void getPhones_sizeInvalido_400() throws Exception {
        this.mockMvc
                .perform(get("/phones").param("size", "101").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    @DisplayName("GET /phones con page no numérico devuelve 400")
    void getPhones_pageNoNumerico_400() throws Exception {
        this.mockMvc
                .perform(get("/phones").param("page", "abc").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    @DisplayName("GET /phones?search=apple filtra por marca o nombre")
    void getPhones_filtroMarca_200() throws Exception {
        this.mockMvc
                .perform(get("/phones").param("search", "apple").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(2))
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.content[0].brand").value("Apple"))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("GET /phones?name=listaVacia sin coincidencias devuelve 200 y lista vacía")
    void getPhones_sinResultados_200ListaVacia() throws Exception {
        this.mockMvc
                .perform(get("/phones").param("search", "listaVacia").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(0))
                .andExpect(jsonPath("$.content").isEmpty())
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("GET /phones/{id} devuelve el detalle completo con variantes y similares")
    void getPhoneDetail_existe_200() throws Exception {
        this.mockMvc
                .perform(get("/phones/{id}", "SMG-S24U").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.brand").value("Samsung"))
                .andExpect(jsonPath("$.name").value("Galaxy S24 Ultra"))
                .andExpect(jsonPath("$.specs.battery").value("5000 mAh"))
                .andExpect(jsonPath("$.storageOptions.length()").value(3))
                .andExpect(jsonPath("$.colorOptions.length()").value(4))
                .andExpect(jsonPath("$.similarProducts.length()").value(5))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("GET /phones/{id} con id inexistente devuelve 404 con el error estándar")
    void getPhoneDetail_noExiste_404() throws Exception {
        this.mockMvc
                .perform(get("/phones/{id}", "NO-EXISTE").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").exists())
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("GET /phones/{id}/similar devuelve los de la misma marca sin el propio")
    void getSimilarPhones_existe_200() throws Exception {
        this.mockMvc
                .perform(get("/phones/{id}/similar", "APL-I15PM").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value("APL-IP13-128"))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("GET /phones/{id}/price devuelve el precio del almacenamiento elegido")
    void getPhonePrice_existe_200() throws Exception {
        this.mockMvc
                .perform(get("/phones/{id}/price", "SMG-S24U")
                        .param("storage", "512 GB")
                        .header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.price").value(1329.0))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @Transactional
    @DisplayName("POST /phones crea el teléfono y devuelve 201 con el id generado")
    void createPhone_ok_201() throws Exception {
        this.mockMvc
                .perform(post("/phones")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.phoneBody("SMG", "Galaxy S25", COLORES, ALMACENAMIENTOS)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("SMG-GALAXY-S25"))
                .andExpect(jsonPath("$.specs.battery").value("6000 mAh"))
                .andExpect(jsonPath("$.colorOptions.length()").value(2))
                .andExpect(jsonPath("$.storageOptions.length()").value(1))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("POST /phones con una marca fuera del listado devuelve 400")
    void createPhone_marcaDesconocida_400() throws Exception {
        this.mockMvc
                .perform(post("/phones")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.phoneBody("Nokia", "3310", COLORES, ALMACENAMIENTOS)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("Marca no encontrada en el listado: Nokia"));
    }

    @Test
    @DisplayName("POST /phones con un id que ya existe devuelve 409")
    void createPhone_idRepetido_409() throws Exception {
        this.mockMvc
                .perform(post("/phones")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.phoneBody("SMG", "S24U", COLORES, ALMACENAMIENTOS)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value(409))
                .andExpect(jsonPath("$.message").value("Ya existe un teléfono con id SMG-S24U"))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @Transactional
    @DisplayName("PUT /phones/{id} edita el teléfono y devuelve el detalle actualizado")
    void updatePhone_existe_200() throws Exception {
        this.mockMvc
                .perform(put("/phones/{id}", "SMG-S24U")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.phoneBody("Samsung", "Teléfono de prueba", COLORES, ALMACENAMIENTOS)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Teléfono de prueba"))
                .andExpect(jsonPath("$.specs.battery").value("6000 mAh"))
                .andExpect(jsonPath("$.colorOptions.length()").value(2))
                .andExpect(jsonPath("$.storageOptions.length()").value(1))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("PUT /phones/{id} sin colores devuelve 400")
    void updatePhone_sinColores_400() throws Exception {
        this.mockMvc
                .perform(put("/phones/{id}", "SMG-S24U")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.phoneBody("Samsung", null, "[]", ALMACENAMIENTOS)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("colorOptions: debe tener al menos 1 elemento"));
    }

    @Test
    @DisplayName("PUT /phones/{id} sin almacenamientos devuelve 400")
    void updatePhone_sinAlmacenamientos_400() throws Exception {
        this.mockMvc
                .perform(put("/phones/{id}", "SMG-S24U")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.phoneBody("Samsung", "S24U", COLORES, "[]")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("storageOptions: debe tener al menos 1 elemento"));
    }

    @Test
    @DisplayName("PUT /phones/{id} con id inexistente devuelve 404")
    void updatePhone_noExiste_404() throws Exception {
        this.mockMvc
                .perform(put("/phones/{id}", "NO-EXISTE")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.phoneBody("Samsung", "Teléfono de prueba", COLORES, ALMACENAMIENTOS)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").exists())
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @Transactional
    @DisplayName("DELETE /phones/{id} elimina el teléfono y devuelve 204")
    void deletePhone_existe_204() throws Exception {
        this.mockMvc
                .perform(delete("/phones/{id}", "SMG-S24U").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isNoContent())
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("DELETE /phones/{id} con id inexistente devuelve 404 con el error estándar")
    void deletePhone_noExiste_404() throws Exception {
        this.mockMvc
                .perform(delete("/phones/{id}", "NO-EXISTE").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").exists())
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    private String phoneBody(
            final String brand, final String name, final String colorOptions, final String storageOptions) {
        return """
            {
              "brand": "%s",
              "name": "%s",
              "description": "Descripción de prueba",
              "basePrice": 999,
              "rating": 4.5,
              "specs": {
                "screen": "6.8 pulgadas", "resolution": "3120 x 1440", "processor": "Snapdragon 8 Gen 3",
                "mainCamera": "200 MP", "selfieCamera": "12 MP", "battery": "6000 mAh",
                "os": "Android 14", "screenRefreshRate": "120 Hz"
              },
              "colorOptions": %s,
              "storageOptions": %s
            }
            """.formatted(brand, name, colorOptions, storageOptions);
    }
}
