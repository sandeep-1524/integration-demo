package com.example.integration.demo;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.beans.factory.annotation.Autowired;
@RestController
public class TestController {

    @Autowired
    private IntegrationService integrationService;

    @GetMapping("/test")
    public String test() {
        RestTemplate restTemplate = new RestTemplate();

        String response = restTemplate.getForObject(
                "https://postman-echo.com/get",
                String.class
        );

        return response;
    }
    @PostMapping("/test-post")
    public ResponseDto testPost(@RequestBody RequestDto input){
        return integrationService.process(input);
    }

}
