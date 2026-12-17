package com.example.dv.planeja_api.security;

import com.example.dv.planeja_api.dominio.usuario.UsuarioRepository;
import com.example.dv.planeja_api.dominio.usuario.model.UsuarioEntity;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.UUID;

@Component
public class JwtService {

    String ALGORITMO = "HmacSHA256";

    @Value("${app.jwt.secret}")
    String secret;

    @Getter
    @Value("${app.jwt.expiration-seconds}")
    private long expirationSeconds;

    @Autowired
    UsuarioRepository usuarioRepository;

    public String gerarToken(UsuarioEntity usuario) {
        long expiration = Instant.now().plusSeconds(expirationSeconds).getEpochSecond();
        String header = base64Url("""
                {"alg": "HS256", "typ": "JWT"
                """);

        String payload = base64Url("""
                {"sub": "%s", "nome": "%s", "exp": %d}
                """.formatted(usuario.getId().toString(), usuario.getNome(), expiration));

        String signature = assinar(header + "." + payload);

        return header + "." + payload + "." + signature;

    }

    private String base64Url(String valor) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(valor.getBytes(StandardCharsets.UTF_8));
    }

    private String assinar(String conteudo) {
    try {
        Mac mac = Mac.getInstance(ALGORITMO);
        byte[] bytesSecret = secret.getBytes(StandardCharsets.UTF_8);
        SecretKeySpec chavePrivada = new SecretKeySpec(bytesSecret, ALGORITMO);
        mac.init(chavePrivada);
        byte[] chavePublica = mac.doFinal(conteudo.getBytes(StandardCharsets.UTF_8));
        return Base64.getUrlEncoder().withoutPadding().encodeToString(chavePublica);

    } catch(Exception e) {
        throw new IllegalStateException("Erro ao gerar jwt", e);
        }
    }

    public boolean isTokenValido(String token) {
        try {
            String[] parteDoToken = token.split("\\.");
            String header = parteDoToken[0];
            String payload = parteDoToken[1];

            String assinaturaEsperada = assinar(header + "." + payload);

            if (!assinaturaEsperada.equals(parteDoToken[2])) {
                return false;
            }

            var payloadDecodificado = Base64.getUrlDecoder().decode(payload);
            var payloadString = new String(payloadDecodificado, StandardCharsets.UTF_8);

            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode json = objectMapper.readTree(payloadString);
            long expiraEm = json.get("exp").asLong();

            long miliSegundoDataHoraAtual = Instant.now().getEpochSecond();

            return miliSegundoDataHoraAtual < expiraEm;
        } catch (RuntimeException e) {
            return false;
        }
    }

    public UsuarioEntity getUsuario(String token) {
        String[] parteToken = token.split("\\.");
        byte[] payloadDecodificado = Base64.getUrlDecoder().decode(parteToken[1]);
        String payload = new String(payloadDecodificado, StandardCharsets.UTF_8);

        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(payload);

        String id = json.get("sub").asString();

        var usuario = usuarioRepository.findById(UUID.fromString(id))
                .orElseThrow( () -> new RuntimeException("Erro ao tentar resolver usuario"));

        return usuario;
    }
}
