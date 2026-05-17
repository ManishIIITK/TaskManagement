package com.resilientDev.TaskManagement.constants;


import java.util.Set;

public class AppConstants {

    private AppConstants() {}

    public static final String DEFAULT_PAGE_NUMBER = "0";
    public static final String DEFAULT_PAGE_SIZE = "10";
    public static final String DEFAULT_SORT_BY = "createdAt";
    public static final String DEFAULT_SORT_DIRECTION = "desc";

    public static final Set<String>
            ALLOWED_SORT_FIELDS = Set.of(
            "id",
            "title",
            "status",
            "createdAt",
            "updatedAt"
    );
}
