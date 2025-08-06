package org.kosa.hello.demo;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;

@RestController
@RequestMapping("/")
public class EchoController {

    // Handles: curl https://www.example.com
    @GetMapping
    public String echoGet() {
        return "GET request received";
    }

    // Handles: curl -X POST https://api.example.com/users
    @PostMapping("/users")
    public String echoPost() {
        return "POST request to /users received";
    }

    // Handles: curl -X DELETE https://api.example.com/users/123
    @DeleteMapping("/users/{id}")
    public String echoDelete(@PathVariable String id) {
        return "DELETE request to /users/" + id + " received";
    }

    // Handles: curl -H "Content-Type: application/json" https://api.example.com/data
    @GetMapping("/data")
    public String echoGetWithHeader(@RequestHeader(HttpHeaders.CONTENT_TYPE) String contentType) {
        return "GET request to /data with Content-Type: " + contentType + " received";
    }

    // Handles: curl -H "Authorization: Bearer my-secret-token" https://api.example.com/me
    @GetMapping("/me")
    public String echoGetWithAuthorization(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        return "GET request to /me with Authorization: " + authorization + " received";
    }

    // Handles: curl -X POST -d "name=gemini&job=assistant" https://api.example.com/register
    @PostMapping(value = "/register", consumes = "application/x-www-form-urlencoded")
    public String echoPostWithFormData(@RequestParam MultiValueMap<String, String> formData) {
        return "POST request to /register with form data: " + formData.toString() + " received";
    }

    // Handles: curl -X POST -H "Content-Type: application/json" -d '{"name": "gemini", "job": "assistant"}' https://api.example.com/register
    @PostMapping(value = "/register", consumes = "application/json")
    public String echoPostWithJson(@RequestBody Map<String, String> jsonData) {
        return "POST request to /register with JSON data: " + jsonData.toString() + " received";
    }

    // Handles: curl -o page.html https://www.example.com
    // Note: Spring Boot can't directly handle the -o flag as it's a client-side curl feature.
    // This endpoint will just return the content that would be saved to the file.
    @GetMapping("/page.html")
    public String echoGetForFile() {
        return "<html><body><h1>This is the page content.</h1></body></html>";
    }

    // Handles: curl -O https://example.com/downloads/installer.pkg
    // The -O flag is also a client-side feature. This endpoint will return the content.
    @GetMapping("/downloads/installer.pkg")
    public String echoGetForInstaller() {
        return "This is the installer package content.";
    }

    // Handles: curl -u username:password https://private.example.com/data
    @GetMapping("/private/data")
    public String echoGetWithBasicAuth(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        return "GET request to /private/data with Basic Auth: " + authorization + " received";
    }
}
