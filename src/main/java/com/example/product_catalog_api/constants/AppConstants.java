package com.example.product_catalog_api.constants;

public final class AppConstants {

    // Prevent instantiation
    private AppConstants() {}

    // Pagination and Sorting defaults
    public static final String DEFAULT_PAGE_NUMBER = "0";
    public static final String DEFAULT_PAGE_SIZE = "10";
    public static final String DEFAULT_SORT_BY = "id";
    public static final String DEFAULT_SORT_DIRECTION = "asc";

    // API Response Messages
    public static final String PRODUCT_DELETED_SUCCESS = "Product deleted successfully.";
    public static final String CATEGORY_DELETED_SUCCESS = "Category deleted successfully.";

    // File Validation Configuration limits
    public static final long MAX_FILE_SIZE = 5 * 1024 * 1024; // 5MB
}