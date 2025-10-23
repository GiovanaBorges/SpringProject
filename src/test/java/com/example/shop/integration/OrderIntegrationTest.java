package com.example.shop.integration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.assertj.core.api.Assertions.assertThat;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import com.example.shop.repositories.OrderRepository;
import com.example.shop.repositories.UserRepository;
import com.example.shop.DTOS.OrderDTO;
import com.example.shop.config.TestSecurityConfig;
import com.example.shop.models.Order;
import com.example.shop.models.User;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;


@AutoConfigureMockMvc
@Import(TestSecurityConfig.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OrderIntegrationTest {
    
    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private MockMvc mockMvc;

    private Long orderId;
    private Long userId;

    @BeforeEach
    void setUp() {
        orderRepository.deleteAll();
        userRepository.deleteAll();

        User user = new User();
        user.setName("Giovana");
        user.setEmail("gio@example.com");
        user.setPassword("123456");
        user.setRole(com.example.shop.ENUM.RolesEnum.ADM);
        userRepository.save(user);

        Order order = new Order();
        order.setName("Mouse Gamer");
        order.setDescription("RGB e silencioso");
        order.setUser(user);
        orderRepository.save(order);

        orderId = order.getId(); 
        userId = order.getId();
    }

    @Test
    void shouldCreateProduct(){
        User user = userRepository.save(User.builder()
            .email("email@email.com")
            .name("Giovana")
            .password("asdjao12389")
            .role(com.example.shop.ENUM.RolesEnum.ADM)
            .build());

        OrderDTO dtoOrder = OrderDTO.builder()
            .description("produto incrivel perfeito")
            .name("produto limpeza")
            .user_id(user.getId())
            .build();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<OrderDTO> request = new HttpEntity<>(dtoOrder, headers);

        ResponseEntity<Order> postResponse = restTemplate.postForEntity(
        "http://localhost:" + port + "/orders/" + user.getId(),
            request,
            Order.class
            );


        assertThat(postResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(postResponse.getBody()).isNotNull();
        assertThat(postResponse.getBody().getName()).isEqualTo("produto limpeza");


        ResponseEntity<Order> getResponse = restTemplate.getForEntity(
            "http://localhost:" + port + "/orders/" + postResponse.getBody().getId(),
            Order.class
            );
        
        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(getResponse.getBody().getName()).isEqualTo("produto limpeza");
    }

    @Test
    void shouldFindOrderById() throws Exception {
       mockMvc.perform(get("/orders/" + orderId)
            .contentType(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(orderId))
            .andExpect(jsonPath("$.name").value("Mouse Gamer"))
            .andExpect(jsonPath("$.description").value("RGB e silencioso"))
            .andExpect(jsonPath("$.user_id").value(userId));
    }

    @Test
    void shouldReturnNotFoundWhenOrderDoesNotExist() throws Exception {
        mockMvc.perform(get("/orders/99999")
            .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound());
}
}
