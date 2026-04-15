package com.example.sportchoice1.client;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

public interface SportClient {

    @GetMapping("/sport/{id}")
    Sport getSport(@PathVariable String id );
}
