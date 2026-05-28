package com.example.demo.endpoint.rest.controller.health;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HelloControllerTest {

    @Test

    void hello() {
        assertEquals("hello word!",new HelloController().hello());
    }

}