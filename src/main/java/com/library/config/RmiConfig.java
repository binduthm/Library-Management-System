package com.library.config;

import com.library.rmi.LibraryRemoteService;
import org.springframework.context.annotation.Configuration;
import jakarta.annotation.PostConstruct;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

@Configuration
public class RmiConfig {

    private final LibraryRemoteService libraryRemoteService;

    public RmiConfig(LibraryRemoteService libraryRemoteService) {
        this.libraryRemoteService = libraryRemoteService;
    }

    @PostConstruct
    public void initRmi() {
        try {
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("LibraryService", libraryRemoteService);
        } catch (Exception e) {
            // Ignore if registry already exists when context reloads in tests
        }
    }
}
