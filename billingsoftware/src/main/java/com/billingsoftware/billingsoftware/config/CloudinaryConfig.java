package com.billingsoftware.billingsoftware.config;

import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration // ប្រាប់ Spring ថា Class នេះប្រើសម្រាប់កំណត់ការកំណត់ផ្សេងៗ (Setup)
public class CloudinaryConfig {

    @Value("${cloudinary.cloud-name}")
    private String cloudName;

    @Value("${cloudinary.api-key}")
    private String apiKey;

    @Value("${cloudinary.api-secret}")
    private String apiSecret;

    @Bean // បង្កើតជា Bean ដើម្បីឱ្យយើងអាចហៅប្រើ Cloudinary ក្នុង Service ផ្សេងៗបាន
    public Cloudinary cloudinary() {
        Map<String, String> config = new HashMap<>();
        config.put("cloud_name", cloudName);
        config.put("api_key", apiKey);
        config.put("api_secret", apiSecret);
        return new Cloudinary(config);
    }
}