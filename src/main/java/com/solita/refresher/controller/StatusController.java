package com.solita.refresher.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.solita.refresher.dto.StatusDTO;

@RestController
@RequestMapping("/api/v1")
public class StatusController {

    @GetMapping("/status")
    public StatusDTO getStatus() {
        return new StatusDTO("ok", 0);
    }
}
