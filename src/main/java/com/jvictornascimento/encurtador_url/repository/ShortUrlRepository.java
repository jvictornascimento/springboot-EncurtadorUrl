package com.jvictornascimento.encurtador_url.repository;

import com.jvictornascimento.encurtador_url.model.ShortUrlModel;
import org.springframework.data.cassandra.repository.CassandraRepository;

public interface ShortUrlRepository extends CassandraRepository<ShortUrlModel, String> {
}
