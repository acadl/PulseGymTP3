package com.ailton.PulseGym.service;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.time.Instant;

@Service
public class AcessoService {

    private static final long TTL_MS = 5 * 60 * 1000L; // 5 minutos em ms

    private final Map<Long, TokenEntry> store = new ConcurrentHashMap<>();

    public String gerarToken(Long alunoId) {
        String token = UUID.randomUUID().toString();
        store.put(alunoId, new TokenEntry(token, Instant.now().toEpochMilli() + TTL_MS));
        return token;
    }

    public boolean validarToken(Long alunoId, String token) {
        TokenEntry entry = store.get(alunoId);
        if (entry == null) return false;
        if (Instant.now().toEpochMilli() > entry.expiraEm) {
            store.remove(alunoId); // limpa expirado
            return false;
        }
        return token.equals(entry.token);
    }

    private record TokenEntry(String token, long expiraEm) {}
}