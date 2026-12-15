package com.ifba.themis.config;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;


@Converter
public class CriptografiaConverter implements AttributeConverter<String, String> {

    private static final String CHAVE = System.getenv().getOrDefault("THEMIS_CHAVE", "trocar-esta-chave-antes-de-usar");

    @Override
    public String convertToDatabaseColumn(String texto) {
        if (texto == null) {
            return null;
        }
        try {
            byte[] criptografado = cipher(Cipher.ENCRYPT_MODE).doFinal(texto.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(criptografado);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criptografar", e);
        }
    }

    @Override
    public String convertToEntityAttribute(String textoCriptografado) {
        if (textoCriptografado == null) {
            return null;
        }
        try {
            byte[] bytes = Base64.getDecoder().decode(textoCriptografado);
            return new String(cipher(Cipher.DECRYPT_MODE).doFinal(bytes), StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao descriptografar", e);
        }
    }

    private Cipher cipher(int modo) throws Exception {
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        byte[] chave = sha.digest(CHAVE.getBytes(StandardCharsets.UTF_8));
        byte[] iv = Arrays.copyOf(sha.digest(chave), 16);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(modo, new SecretKeySpec(chave, "AES"), new IvParameterSpec(iv));
        return cipher;
    }
}
