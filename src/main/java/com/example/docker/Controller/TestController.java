package com.example.docker.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RestController
public class TestController {

    @RequestMapping("/")
    public Map<String, Object> getValues(){
        Map<String, Object> data = new HashMap<>();
        data.put("message","Java api is working file");
        data.put("language", Arrays.asList("Java","Python","PHP"));
        data.put("code",1234);
        return data;
    }
}
