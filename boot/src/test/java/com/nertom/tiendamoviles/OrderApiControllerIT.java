package com.nertom.tiendamoviles;

import static com.atlassian.oai.validator.mockmvc.OpenApiValidationMatchers.openApi;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jayway.jsonpath.JsonPath;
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
@DisplayName("API REST: pedidos (integración)")
public class OrderApiControllerIT {

    private static final String API_KEY_HEADER = "X-API-Key";
    private static final String API_KEY = "test-key";
    private static final String OPENAPI_SPEC = "openapi/openapi.yml";

    private static final String COLOR = "Titanium Black";

    @Autowired
    private MockMvc mockMvc;

    @Test
    @Transactional
    @DisplayName("POST /orders crea el pedido pendiente de pago")
    void createOrder_ok_201() throws Exception {
        // 2 × 1329,00 = 2658,00 -> IVA 558,18 = total 3216,18
        this.mockMvc
                .perform(post("/orders")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.orderBody("SMG-S24U", COLOR, "512 GB", 2)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.orderId").exists())
                .andExpect(jsonPath("$.status").value("pending_payment"))
                .andExpect(jsonPath("$.items.length()").value(1))
                .andExpect(jsonPath("$.items[0].name").value("Galaxy S24 Ultra"))
                .andExpect(jsonPath("$.items[0].imageUrl")
                        .value("https://tienda-moviles.example.com/images/SMG-S24U-titanium-black.webp"))
                .andExpect(jsonPath("$.items[0].unitPrice").value(132900))
                .andExpect(jsonPath("$.items[0].lineSubtotal").value(265800))
                .andExpect(jsonPath("$.subtotal").value(265800))
                .andExpect(jsonPath("$.taxRate").value(21))
                .andExpect(jsonPath("$.taxAmount").value(55818))
                .andExpect(jsonPath("$.total").value(321618))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("POST /orders con un color que el teléfono no tiene devuelve 404")
    void createOrder_colorNoExiste_404() throws Exception {
        this.mockMvc
                .perform(post("/orders")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.orderBody("SMG-S24U", "Rosa", "512 GB", 1)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value("Teléfono con id SMG-S24U: color Rosa no encontrado"))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("POST /orders con cantidad 0 devuelve 400")
    void createOrder_cantidadCero_400() throws Exception {
        this.mockMvc
                .perform(post("/orders")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.orderBody("SMG-S24U", COLOR, "512 GB", 0)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value(containsString("quantity")));
    }

    @Test
    @Transactional
    @DisplayName("POST /orders/{id}/payment paga el pedido pendiente de pago")
    void payOrder_ok_200() throws Exception {
        final String orderId = this.createOrderId();

        this.mockMvc
                .perform(post("/orders/" + orderId + "/payment").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value(orderId))
                .andExpect(jsonPath("$.status").value("paid"))
                .andExpect(jsonPath("$.total").value(321618))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @Transactional
    @DisplayName("POST /orders/{id}/payment con un pedido ya pagado devuelve 409")
    void payOrder_yaPagado_409() throws Exception {
        final String orderId = this.createOrderId();
        this.mockMvc
                .perform(post("/orders/" + orderId + "/payment").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk());

        this.mockMvc
                .perform(post("/orders/" + orderId + "/payment").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value(409))
                .andExpect(jsonPath("$.message")
                        .value("No se puede pagar el pedido con id " + orderId
                                + " porque su estado es paid, el pedido debe estar pendiente de pago"))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("POST /orders/{id}/payment con un pedido que no existe devuelve 404")
    void payOrder_noExiste_404() throws Exception {
        final String id = "f47ac10b-58cc-4372-a567-0e02b2c3d479";

        this.mockMvc
                .perform(post("/orders/" + id + "/payment").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value("Pedido con id " + id + " no encontrado"))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("POST /orders/{id}/payment con un id que no es UUID devuelve 400")
    void payOrder_idNoUuid_400() throws Exception {
        this.mockMvc
                .perform(post("/orders/abc/payment").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("Valor no válido para el parámetro id"));
    }

    @Test
    @Transactional
    @DisplayName("POST /orders/{id}/cancel cancela el pedido pendiente de pago")
    void cancelOrder_ok_200() throws Exception {
        final String orderId = this.createOrderId();

        this.mockMvc
                .perform(post("/orders/" + orderId + "/cancel").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value(orderId))
                .andExpect(jsonPath("$.status").value("cancelled"))
                .andExpect(jsonPath("$.total").value(321618))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @Transactional
    @DisplayName("POST /orders/{id}/cancel con un pedido pagado devuelve 409")
    void cancelOrder_pagado_409() throws Exception {
        final String orderId = this.createOrderId();
        this.mockMvc
                .perform(post("/orders/" + orderId + "/payment").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk());

        this.mockMvc
                .perform(post("/orders/" + orderId + "/cancel").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value(409))
                .andExpect(jsonPath("$.message")
                        .value("No se puede cancelar el pedido con id " + orderId
                                + " porque su estado es paid, el pedido debe estar pendiente de pago"))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("POST /orders/{id}/cancel con un pedido que no existe devuelve 404")
    void cancelOrder_noExiste_404() throws Exception {
        final String id = "f47ac10b-58cc-4372-a567-0e02b2c3d479";

        this.mockMvc
                .perform(post("/orders/" + id + "/cancel").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value("Pedido con id " + id + " no encontrado"))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("POST /orders/{id}/cancel con un id que no es UUID devuelve 400")
    void cancelOrder_idNoUuid_400() throws Exception {
        this.mockMvc
                .perform(post("/orders/abc/cancel").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("Valor no válido para el parámetro id"));
    }

    @Test
    @DisplayName("POST /orders con la lista vacía devuelve 400")
    void createOrder_listaVacia_400() throws Exception {
        this.mockMvc
                .perform(post("/orders")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("[]"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    @Transactional
    @DisplayName("GET /orders/{id} devuelve el pedido")
    void getOrderDetail_ok_200() throws Exception {
        final String respuesta = this.mockMvc
                .perform(post("/orders")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.orderBody("SMG-S24U", COLOR, "512 GB", 2)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        final String orderId = JsonPath.read(respuesta, "$.orderId");

        this.mockMvc
                .perform(get("/orders/" + orderId).header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value(orderId))
                .andExpect(jsonPath("$.createdAt").exists())
                .andExpect(jsonPath("$.status").value("pending_payment"))
                .andExpect(jsonPath("$.items.length()").value(1))
                .andExpect(jsonPath("$.items[0].name").value("Galaxy S24 Ultra"))
                .andExpect(jsonPath("$.items[0].imageUrl")
                        .value("https://tienda-moviles.example.com/images/SMG-S24U-titanium-black.webp"))
                .andExpect(jsonPath("$.items[0].unitPrice").value(132900))
                .andExpect(jsonPath("$.items[0].quantity").value(2))
                .andExpect(jsonPath("$.total").value(321618))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("GET /orders/{id} con un pedido que no existe devuelve 404")
    void getOrderDetail_noExiste_404() throws Exception {
        final String id = "f47ac10b-58cc-4372-a567-0e02b2c3d479";

        this.mockMvc
                .perform(get("/orders/" + id).header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value("Pedido con id " + id + " no encontrado"))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @DisplayName("GET /orders/{id} con un id que no es UUID devuelve 400")
    void getOrderDetail_idNoUuid_400() throws Exception {
        this.mockMvc
                .perform(get("/orders/abc").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("Valor no válido para el parámetro id"));
    }

    @Test
    @DisplayName("GET /orders sin pedidos devuelve 200 y lista vacía")
    void getOrderList_sinPedidos_200ListaVacia() throws Exception {
        this.mockMvc
                .perform(get("/orders").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0))
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    @Test
    @Transactional
    @DisplayName("GET /orders devuelve los pedidos")
    void getOrderList_conPedidos_200() throws Exception {
        final String respuesta = this.mockMvc
                .perform(post("/orders")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.orderBody("SMG-S24U", COLOR, "512 GB", 2)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        final String orderId = JsonPath.read(respuesta, "$.orderId");

        this.mockMvc
                .perform(get("/orders").header(API_KEY_HEADER, API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].orderId").value(orderId))
                .andExpect(jsonPath("$[0].status").value("pending_payment"))
                .andExpect(jsonPath("$[0].total").value(321618))
                .andExpect(jsonPath("$[0].createdAt").exists())
                .andExpect(jsonPath("$[0].items").doesNotExist())
                .andExpect(openApi().isValid(OPENAPI_SPEC));
    }

    private String orderBody(final String id, final String color, final String storage, final int quantity) {
        return """
            [ { "id": "%s", "colorOption": "%s", "storageOption": "%s", "quantity": %d } ]
            """.formatted(id, color, storage, quantity);
    }

    private String createOrderId() throws Exception {
        final String respuesta = this.mockMvc
                .perform(post("/orders")
                        .header(API_KEY_HEADER, API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.orderBody("SMG-S24U", COLOR, "512 GB", 2)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        return JsonPath.read(respuesta, "$.orderId");
    }
}
