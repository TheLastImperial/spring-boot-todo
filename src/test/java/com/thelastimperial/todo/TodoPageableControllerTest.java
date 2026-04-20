package com.thelastimperial.todo;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.web.servlet.client.RestTestClient;

import com.thelastimperial.todo.api.rq.TodoCreateRq;

@SpringBootTest(
    webEnvironment = WebEnvironment.RANDOM_PORT
)
@AutoConfigureRestTestClient
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TodoPageableControllerTest {
    @Autowired
    private RestTestClient restTestClient;

    @BeforeAll
    public void setUp(){
        TodoCreateRq request = TodoCreateRq.builder()
            .name("Nombre")
            .description("Description")
            .state("TODO")
            .build();

        restTestClient.post()
            .uri("/todos")
            .body(request)
            .exchange()
            .expectStatus().isCreated();

        restTestClient.post()
            .uri("/todos")
            .body(request)
            .exchange()
            .expectStatus().isCreated();

        restTestClient.post()
            .uri("/todos")
            .body(request)
            .exchange()
            .expectStatus().isCreated();

        request.setState("DOING");

        restTestClient.post()
            .uri("/todos")
            .body(request)
            .exchange()
            .expectStatus().isCreated();

        restTestClient.post()
            .uri("/todos")
            .body(request)
            .exchange()
            .expectStatus().isCreated();

        request.setState("DONE");

        restTestClient.post()
            .uri("/todos")
            .body(request)
            .exchange()
            .expectStatus().isCreated();
    }

    @Test
    @Order(1)
    public void getAllTest(){
        restTestClient.get()
            .uri("/todos")
            .exchange()
            .expectBody()
            .jsonPath("$.content").isArray()
            .jsonPath("$.content.length()").isEqualTo(5)
            .jsonPath("$.last").isEqualTo(false);

        restTestClient.get()
            .uri("/todos?page=2")
            .exchange()
            .expectBody()
            .jsonPath("$.content").isArray()
            .jsonPath("$.content.length()").isEqualTo(1)
            .jsonPath("$.last").isEqualTo(true);
    }

    @Test
    @Order(2)
    public void getTodoTest(){
        restTestClient.get()
        .uri("/todos?state=TODO")
        .exchange()
        .expectBody()
        .jsonPath("$.content.length()").isEqualTo(3);
    }

    @Test
    @Order(3)
    public void getDoingTest(){
        restTestClient.get()
        .uri("/todos?state=DOING")
        .exchange()
        .expectBody()
        .jsonPath("$.content.length()").isEqualTo(2);
    }

    @Test
    @Order(4)
    public void getDoneTest(){
        restTestClient.get()
        .uri("/todos?state=DONE")
        .exchange()
        .expectBody()
        .jsonPath("$.content.length()").isEqualTo(1);
    }
}
