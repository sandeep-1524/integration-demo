package com.example.integration.demo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class IntegrationService {
    @Value("${external.api.url}")
    private String externalUrl;
    public ResponseDto process(RequestDto input) {

        RestTemplate restTemplate = new RestTemplate();

        ExternalRequestDto transformed = new ExternalRequestDto();

        String name = input.getName();
        String maskedName = name.charAt(0) + "****";

        transformed.setCustomerName(maskedName);
        transformed.setTxnAmount(input.getAmount());

        ResponseDto responseDto = new ResponseDto();

        try {
            String response = restTemplate.postForObject(
                    externalUrl,
                    transformed,
                    String.class
            );

            responseDto.setStatus("SUCCESS");
            responseDto.setMessage("Request processed successfully");
            responseDto.setData(response);

        } catch (Exception e) {
            responseDto.setStatus("FAILED");
            responseDto.setMessage("External service is down");
            responseDto.setData(null);
        }

        return responseDto;
    }
}