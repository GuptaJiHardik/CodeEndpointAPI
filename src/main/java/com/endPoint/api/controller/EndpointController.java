package com.endPoint.api.controller;

import com.endPoint.api.entity.EndPointEntity;
import com.endPoint.api.service.EndpointService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/code")
public class EndpointController {

    @Autowired
    private EndpointService endpointService;


    @PostMapping("/post")
    public String postCode(@RequestBody String code) {
        endpointService.saveUser(code);
        return "done";
    }

    @GetMapping("/{Id}")
    public String getCode(@PathVariable Long Id) {
        return endpointService.getCode(Id);
    }

    @GetMapping("/all")
    public String getAllCodes() {
        return endpointService.getAllCodes();
    }
}
