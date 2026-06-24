package com.jvictornascimento.encurtador_url.service;

import com.jvictornascimento.encurtador_url.model.ShortURLDTO;
import com.jvictornascimento.encurtador_url.model.URLDTO;
import com.jvictornascimento.encurtador_url.model.ShortUrlModel;
import com.jvictornascimento.encurtador_url.repository.ShortUrlRepository;
import org.hashids.Hashids;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class ShortUrlService {
    private final Hashids hashids;
    private final SequenceService sequenceService;
    private final ShortUrlRepository repository;

    public ShortUrlService(Hashids hashids, SequenceService sequenceService, ShortUrlRepository repository) {
        this.hashids = hashids;
        this.sequenceService = sequenceService;
        this.repository = repository;
    }

    public String getLongUrl(String shortUrl) {
        var model = repository.findById(shortUrl).orElseThrow(()-> new RuntimeException("Url not Found"));
        return model.getLongUrl();
    }

    public ShortURLDTO shortenerURL(URLDTO longUrl) {
        var hash = hashids.encode(sequenceService.nextId());

        var shortURl = new ShortUrlModel(hash, longUrl.URL(), LocalDateTime.now());
        repository.save(shortURl);


       return new ShortURLDTO(hash);
    }

}
