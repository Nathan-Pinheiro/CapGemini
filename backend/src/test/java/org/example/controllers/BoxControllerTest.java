package org.example.controllers;

import org.example.repositories.BoxRepository;
import org.glassfish.jaxb.core.v2.TODO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.MariaDBContainer;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.junit.jupiter.Container;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.nullValue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@Testcontainers
@AutoConfigureMockMvc
@SpringBootTest
@ActiveProfiles("test")
class BoxControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @SuppressWarnings("resource")
    @Container
    static MariaDBContainer<?> mariadb = new MariaDBContainer<>("mariadb:10.11")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void configure(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", mariadb::getJdbcUrl);
        registry.add("spring.datasource.username", mariadb::getUsername);
        registry.add("spring.datasource.password", mariadb::getPassword);
    }

    @Test
    void testAddFullyDescribedBoxWorks() throws Exception
    {
        String content = """
        {
          "name": "Boite de test 4",
          "quantity": 25,
          "description": "Nouvelle boîte",
          "coordinate": { "latitude": "3.0", "longitude": "3.0" }
        }
        """;

        mockMvc.perform(post("/box")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("name").value("Boite de test 4"))
            .andExpect(jsonPath("quantity").value(25))
            .andExpect(jsonPath("description").value("Nouvelle boîte"))
            .andExpect(jsonPath("coordinate.latitude").value("3.0"))
            .andExpect(jsonPath("coordinate.longitude").value("3.0")
        );
    }

    @Test
    void testAddNoDescriptionBoxFail() throws Exception
    {
        String content = """
        {
          "name": "Boite de test 4",
          "quantity": 25,
          "coordinate": { "latitude": "3.0", "longitude": "3.0" }
        }
        """;

        mockMvc.perform(post("/box")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("name").value("Boite de test 4"))
            .andExpect(jsonPath("quantity").value(25))
            .andExpect(jsonPath("description").value(nullValue()))
            .andExpect(jsonPath("coordinate.latitude").value("3.0"))
            .andExpect(jsonPath("coordinate.longitude").value("3.0"));
    }

    @Test
    void testAddNoNameBoxFail() throws Exception
    {
        String content = """
        {
          "quantity": 25,
          "description": "Nouvelle boîte",
          "coordinate": { "latitude": "3.0", "longitude": "3.0" }
        }
        """;

        mockMvc.perform(post("/box")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content))
            .andExpect(status().isBadRequest())
            .andExpect(content().string(containsString("Validation failed: name -> Name cannot be empty;")));
    }

    @Test
    void testAddNoQuantityBoxFail() throws Exception
    {
        String content = """
        {
          "name": "Boite de test 4",
          "description": "Nouvelle boîte",
          "coordinate": { "latitude": "3.0", "longitude": "3.0" }
        }
        """;

        mockMvc.perform(post("/box")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content))
            .andExpect(status().isBadRequest())
            .andExpect(content().string(containsString("Validation failed: quantity -> Quantity cannot be empty;")));
    }

    @Test
    void testAddNoCoordinateBoxFail() throws Exception
    {
        String content = """
        {
          "name": "Boite de test 4",
          "quantity": 25,
          "description": "Nouvelle boîte"
        }
        """;

        mockMvc.perform(post("/box")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content))
            .andExpect(status().isBadRequest())
            .andExpect(content().string(containsString("Validation failed: coordinate -> Coordinate cannot be empty;")));
    }

    @Test
    void testGetAllBoxes() throws Exception
    {
        mockMvc.perform(get("/box"))

            .andExpect(status().isOk())

            .andExpect(jsonPath("$[0].name").value("Boite de test 1"))
            .andExpect(jsonPath("$[0].description").value("descr1"))
            .andExpect(jsonPath("$[0].quantity").value(10))
            .andExpect(jsonPath("$[0].coordinate.longitude").value(0.0))
            .andExpect(jsonPath("$[0].coordinate.latitude").value(0.0))

            .andExpect(jsonPath("$[1].name").value("Boite de test 2"))
            .andExpect(jsonPath("$[1].description").value("descr2"))
            .andExpect(jsonPath("$[1].quantity").value(15))
            .andExpect(jsonPath("$[1].coordinate.longitude").value(1.0))
            .andExpect(jsonPath("$[1].coordinate.latitude").value(1.0))

            .andExpect(jsonPath("$[2].name").value("Boite de test 3"))
            .andExpect(jsonPath("$[2].description").value("descr3"))
            .andExpect(jsonPath("$[2].quantity").value(20))
            .andExpect(jsonPath("$[2].coordinate.longitude").value(2.0))
            .andExpect(jsonPath("$[2].coordinate.latitude").value(2.0));
    }

    @Test
    void testGetExistingBox() throws Exception
    {
        mockMvc.perform(get("/box/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("name").value("Boite de test 1"))
            .andExpect(jsonPath("description").value("descr1"))
            .andExpect(jsonPath("quantity").value(10))
            .andExpect(jsonPath("coordinate.longitude").value(0.0))
            .andExpect(jsonPath("coordinate.latitude").value(0.0));

        mockMvc.perform(get("/box/2"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("name").value("Boite de test 2"))
            .andExpect(jsonPath("description").value("descr2"))
            .andExpect(jsonPath("quantity").value(15))
            .andExpect(jsonPath("coordinate.longitude").value(1.0))
            .andExpect(jsonPath("coordinate.latitude").value(1.0));

        mockMvc.perform(get("/box/3"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("name").value("Boite de test 3"))
            .andExpect(jsonPath("description").value("descr3"))
            .andExpect(jsonPath("quantity").value(20))
            .andExpect(jsonPath("coordinate.longitude").value(2.0))
            .andExpect(jsonPath("coordinate.latitude").value(2.0));
    }

    @Test
    void testGetNonExistingBox() throws Exception
    {
        mockMvc.perform(get("/box/4"))
            .andExpect(status().isNotFound());
    }

    @Test
    void testModifyExistingBox() throws Exception
    {
        String content = """
        {
          "name": "Boite de test 3",
          "quantity": 25,
          "description": "Boîte modifiée",
          "coordinate": { "latitude": "3.0", "longitude": "3.0" }
        }
        """;

        mockMvc.perform(put("/box/3")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("name").value("Boite de test 3"))
            .andExpect(jsonPath("description").value("Boîte modifiée"))
            .andExpect(jsonPath("quantity").value(25))
            .andExpect(jsonPath("coordinate.longitude").value(3.0))
            .andExpect(jsonPath("coordinate.latitude").value(3.0));
    }

    @Test
    void testModifyWithoutContent() throws Exception
    {
        mockMvc.perform(put("/box/4"))
            .andExpect(status().isBadRequest())
            .andExpect(content().string(containsString("Request body is missing or invalid")));
    }

    @Test
    void testModifyNonExistingBox() throws Exception
    {
        String content = """
        {
          "name": "Boite de test 4",
          "quantity": 25,
          "description": "Nouvelle boîte",
          "coordinate": { "latitude": "3.0", "longitude": "3.0" }
        }
        """;

        mockMvc.perform(put("/box/4")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content))
            .andExpect(status().isNotFound());
    }

    @Autowired
    private BoxRepository boxRepository;

    @Test
    @DirtiesContext
    void testDeleteExistingBox() throws Exception
    {
        assertTrue(boxRepository.existsById(3));

        mockMvc.perform(delete("/box/3"))
            .andExpect(status().isOk());

        assertFalse(boxRepository.existsById(3));
    }

    @Test
    void testDeleteNonExistingBox() throws Exception
    {
        mockMvc.perform(delete("/box/4"))
                .andExpect(status().isNotFound());
    }
}
