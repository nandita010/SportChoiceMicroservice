package com.example.sportchoice1.controller;

import com.example.sportchoice1.service.SportService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

public class SportController {

    @RestController
    @RequestMapping("/sport")
    public class SportController {
        private final SportService sportService;

        public SporttController(SportService paymentService) {
            this.sportService = sportService;
        }

    /*    @PostMapping("/sport")
        public Sport payReservation(@PathVariable long reservationId) {
            return sportService;
        }
/*
    }



}




