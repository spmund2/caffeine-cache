package com.bsl.config;

import org.springframework.boot.autoconfigure.cache.CacheProperties;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.github.benmanes.caffeine.cache.Caffeine;

import java.util.concurrent.TimeUnit;

@Configuration
@EnableCaching
public class CacheConfig {

    @Bean
    public CacheManager cacheManager() {
        // Here you can customize your Caffeine CacheManager configuration
        Caffeine<Object, Object> caffeineCacheBuilder = Caffeine.newBuilder()
                .initialCapacity(100)
                .maximumSize(500)
                .expireAfterAccess(10, TimeUnit.MINUTES)
                .recordStats();
        CaffeineCache caffeineCache = new CaffeineCache("employees", caffeineCacheBuilder.build());
        CaffeineCache productCache = new CaffeineCache("product", caffeineCacheBuilder.build());
        SimpleCacheManager cacheManager = new SimpleCacheManager();
        cacheManager.setCaches(java.util.Arrays.asList(caffeineCache, productCache));
        return cacheManager;
    }



}
