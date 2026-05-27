package com.example.studentCRUD2.Controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class CacheController {

    @Autowired
    private CacheManager cacheManager;

    @GetMapping("/caches")
    public Collection<String> getCaches() {
        return cacheManager.getCacheNames();
    }
}
