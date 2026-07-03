package com.propai.backend;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class CustomErrorController implements ErrorController {

    @RequestMapping(value = "/error", produces = MediaType.TEXT_PLAIN_VALUE)
    @ResponseBody
    public String handleError(HttpServletRequest request) {
        Object status = request.getAttribute("javax.servlet.error.status_code");
        String message = "PropAI backend error";
        if (status != null) {
            try {
                int statusCode = Integer.parseInt(status.toString());
                message = "Error " + statusCode + " on PropAI backend";
                if (statusCode == HttpStatus.NOT_FOUND.value()) {
                    message = "Resource not found.";
                }
            } catch (NumberFormatException ignored) {
            }
        }
        return message;
    }
}
