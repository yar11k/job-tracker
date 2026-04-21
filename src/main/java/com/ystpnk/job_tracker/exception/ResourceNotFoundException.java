package com.ystpnk.job_tracker.exception;

/**
 * Кастомний виняток для ресурсів, які не знайдено.
 * Використовується замість RuntimeException для кращої семантики.
 */
public class ResourceNotFoundException extends RuntimeException {
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    public ResourceNotFoundException(String resourceName, Long id) {
        super(String.format("%s з ID %d не знайдено", resourceName, id));
    }
}