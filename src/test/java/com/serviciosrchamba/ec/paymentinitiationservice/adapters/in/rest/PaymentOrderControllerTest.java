package com.serviciosrchamba.ec.paymentinitiationservice.adapters.in.rest;

import com.serviciosrchamba.ec.api.model.*;
import com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.entity.PaymentOrderEntity;
import com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.repository.PaymentOrderJpaRepository;
import com.serviciosrchamba.ec.paymentinitiationservice.domain.model.PaymentOrderStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
class PaymentOrderControllerTest {

    @Autowired
    TestRestTemplate rest;

    @Autowired
    PaymentOrderJpaRepository repo;

    @Container
    @ServiceConnection
    static MySQLContainer<?> mysql = new MySQLContainer<>("mysql:8.0");

    @BeforeEach
    void cleanDatabase() {
        repo.deleteAll();
    }
    @Test
    void shouldCreatePaymentOrder() {
        var request = new PaymentOrderInitiationRequest(
                "EXT-1",
                new PaymentOrderInitiationRequestDebtorAccount("EC12DEBTOR"),
                new PaymentOrderInitiationRequestDebtorAccount("EC98CREDITOR"),
                new PaymentOrderInitiationRequestInstructedAmount(10.0, "USD"),
                LocalDate.now()
        );
        request.setRemittanceInformation("Factura 001-123");

        var response = rest.postForEntity("/payment-initiation/payment-orders", request, PaymentOrderInitiationResponse.class);
        var body = response.getBody();
        assertEquals(HttpStatus.CREATED, response.getStatusCode());

        assertNotNull(body);
        assertNotNull(body.getPaymentOrderId());
        assertEquals(PaymentOrderStatus.PENDING.name(), body.getStatus());
        assertEquals(1, repo.findAll().size());
    }


    @Test
    void shouldGetPaymentOrderById() {

        var missingId = UUID.randomUUID().toString();
        var entity = new PaymentOrderEntity();
        entity.setPaymentOrderId(missingId);
        entity.setExternalReference("EXT-1");
        entity.setDebtorAccount("EC12DEBTOR");
        entity.setCreditorAccount("EC98CREDITOR");
        entity.setAmount(new BigDecimal("200.0"));
        entity.setCurrency("USD");
        entity.setRemittanceInformation("Factura 001-123");
        entity.setRequestedExecutionDate(LocalDate.now());

        var saved = repo.save(entity);

        var response = rest.getForEntity("/payment-initiation/payment-orders/" + saved.getPaymentOrderId(), PaymentOrder.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(saved.getPaymentOrderId(), response.getBody().getPaymentOrderId());
    }

    @Test
    void shouldThrownNotFoundException() throws IOException {

        var missingId = UUID.randomUUID().toString();

        var response = rest.getForEntity("/payment-initiation/payment-orders/" + missingId, String.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());

        var problemDetail = new ObjectMapper().readValue(response.getBody(), ProblemDetail.class);
        assertEquals(problemDetail.getTitle(), "Resource not found");
        assertEquals(problemDetail.getDetail(), String.format("Payment order with ID '%s' was not found.", missingId));
        assertEquals(problemDetail.getStatus(), HttpStatus.NOT_FOUND.value());
    }

    @Test
    void shouldGetPaymentOrderStatusById() {

        var missingId = UUID.randomUUID().toString();
        var entity = new PaymentOrderEntity();
        entity.setPaymentOrderId(missingId);
        entity.setExternalReference("EXT-1");
        entity.setDebtorAccount("EC12DEBTOR");
        entity.setCreditorAccount("EC98CREDITOR");
        entity.setAmount(new BigDecimal("200.0"));
        entity.setCurrency("USD");
        entity.setRemittanceInformation("Factura 001-123");
        entity.setRequestedExecutionDate(LocalDate.now());

        var saved = repo.save(entity);

        var response = rest.getForEntity("/payment-initiation/payment-orders/" + saved.getPaymentOrderId() + "/status",
                PaymentOrderStatusResponse.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(saved.getPaymentOrderId(), response.getBody().getPaymentOrderId());
        assertEquals(saved.getStatus(), response.getBody().getStatus());
    }

    @Test
    void shouldThrownNotFoundExceptionForOrderStatus() throws IOException {

        var missingId = UUID.randomUUID().toString();

        var response = rest.getForEntity("/payment-initiation/payment-orders/" + missingId + "/status",
                String.class);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());

        var problemDetail = new ObjectMapper().readValue(response.getBody(), ProblemDetail.class);
        assertEquals(problemDetail.getTitle(), "Resource not found");
        assertEquals(problemDetail.getDetail(), String.format("Payment order with ID '%s' was not found.", missingId));
        assertEquals(problemDetail.getStatus(), HttpStatus.NOT_FOUND.value());
    }

    @Test
    void shouldThrownBadRequestCreatePaymentOrder() throws IOException {
        var request = new PaymentOrderInitiationRequest(
                "",
                new PaymentOrderInitiationRequestDebtorAccount("EC12DEBTOR"),
                new PaymentOrderInitiationRequestDebtorAccount("EC98CREDITOR"),
                new PaymentOrderInitiationRequestInstructedAmount(10.0, "USD"),
                LocalDate.now()
        );

        var response = rest.postForEntity("/payment-initiation/payment-orders", request, String.class);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

        assertNotNull(response.getBody());
        var mapper = new ObjectMapper();
        var root = mapper.readTree(response.getBody());

        assertEquals("Validation error", root.get("title").asText());
        assertEquals("One or more fields are invalid. Please verify your request.", root.get("detail").asText());
        assertEquals(400, root.get("status").asInt());

        var invalidFields = root.get("invalidFields");
        System.out.println(invalidFields);
        assertNotNull(invalidFields);
        assertTrue(invalidFields.has("externalReference"));
        assertFalse(invalidFields.has("debtorAccount"));
    }
}