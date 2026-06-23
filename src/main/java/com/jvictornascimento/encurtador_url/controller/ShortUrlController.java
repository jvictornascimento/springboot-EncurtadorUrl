package com.jvictornascimento.encurtador_url.controller;

import com.jvictornascimento.encurtador_url.model.ShortURLDTO;
import com.jvictornascimento.encurtador_url.model.URLDTO;
import com.jvictornascimento.encurtador_url.service.ShortUrlService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/")

public class ShortUrlController {
    private final ShortUrlService service;

    public ShortUrlController(ShortUrlService service) {
        this.service = service;
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> getLongUrl(@PathVariable String shortUrl) {
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(service.getLongUrl(shortUrl)));
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }

    @PostMapping("/shortner")
    public ResponseEntity<ShortURLDTO> shortnerUrl(@RequestBody URLDTO longUrl) {
        return ResponseEntity.ok(service.shortenerURL(longUrl));
    }
}
