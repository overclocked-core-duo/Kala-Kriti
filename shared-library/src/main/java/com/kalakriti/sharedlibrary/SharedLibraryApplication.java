package com.kalakriti.sharedlibrary;

/**
 * Marker class to retain package scanning for components when the shared-library
 * is imported, without exposing a runnable Spring Boot entry point.
 */
public final class SharedLibraryApplication {
    public static void main(String[] args) {
        throw new UnsupportedOperationException("This is a shared library and cannot be run directly.");
    }

    private SharedLibraryApplication() {
        // utility class
    }
}
