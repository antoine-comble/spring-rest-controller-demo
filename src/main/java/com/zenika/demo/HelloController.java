package com.zenika.demo;

import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value="/hello")
public class HelloController {

    @GetMapping
    public HelloResponse hello(@RequestParam(name="username", required = false) String username) {
        if (StringUtils.hasText(username)) {
            return new HelloResponse("Hello " + username);
        }
        return new HelloResponse("Hello");
    }
}
