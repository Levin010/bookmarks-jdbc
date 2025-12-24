package com.levdev.bookmarks_jdbc.domain;

import java.time.Instant;

public record Bookmark(
        Long id,
        String title,
        String url,
        Instant createdAt) {}
