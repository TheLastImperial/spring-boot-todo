package com.thelastimperial.todo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.client.RestTestClient;

import com.thelastimperial.todo.api.rq.TodoCreateRq;
import com.thelastimperial.todo.api.rs.TodoRs;

@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@AutoConfigureRestTestClient
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TodoControllerTest {
    @Autowired
    private RestTestClient restTestClient;
    private TodoRs todoCreated;

    @Test
    @Order(1)
    public void createTest(){
        TodoCreateRq rq = TodoCreateRq.builder()
            .name("name")
            .description("description")
            .state("STATUS")
            .build();

        restTestClient.post()
            .uri("/todos")
            .body(rq)
            .exchange()
            .expectStatus().isCreated()
            .expectBody(TodoRs.class)
            .value(todo -> {
                assertEquals("name", todo.getName());
                assertEquals("description", todo.getDescription());
                todoCreated = todo;
            });
    }

    @Test
    @Order(2)
    public void getTest() {
        assertNotNull(todoCreated);

        restTestClient.get()
            .uri("/todos/" + todoCreated.getId())
            .exchange()
            .expectStatus().isOk()
            .expectBody(TodoRs.class)
            .isEqualTo(todoCreated);
    }
    @Test
    @Order(3)
    public void editTest() {
        assertNotNull(todoCreated);
        TodoCreateRq request = TodoCreateRq.builder().build();
        BeanUtils.copyProperties(todoCreated, request);
        request.setName("ANOTHER NAME");

        restTestClient.put()
            .uri("/todos/" + todoCreated.getId())
            .body(request)
            .exchange()
            .expectStatus().isOk()
            .expectBody(TodoRs.class)
            .value(todo -> {
                assertEquals("ANOTHER NAME", todo.getName());
            });
    }
    @Test
    @Order(4)
    public void deleteTest() {
        restTestClient.delete()
        .uri("/todos/" + todoCreated.getId())
        .exchange()
        .expectStatus().isNoContent();

        restTestClient.get()
            .uri("/todos/" + todoCreated.getId())
            .exchange()
            .expectStatus()
            .isEqualTo(HttpStatus.UNPROCESSABLE_CONTENT);
    }
}
