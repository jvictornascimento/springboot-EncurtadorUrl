package com.jvictornascimento.encurtador_url.config;

import org.hashids.Hashids;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.rowset.serial.SerialStruct;

@Configuration
public class HashidConfig {
    @Value("${hashid.my_secret_key}")
    String key;
    @Bean
    public Hashids hashids() {
        return new Hashids(key, 4,"0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz");
    }
}
