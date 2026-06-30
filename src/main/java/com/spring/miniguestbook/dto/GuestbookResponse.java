package com.spring.miniguestbook.dto;

import lombok.Getter;
import org.hibernate.validator.internal.util.actions.LoadClass;

import java.time.LocalDateTime;

@Getter
public class GuestbookResponse {
    private final Long id;
    private final String name;
    private final String message;
    private final LocalDateTime createdAt;
    private final LocalDateTime modifiedAt;

    public GuestbookResponse(Long id, String name, String message, LocalDateTime createdAt,
                             LocalDateTime modifiedAt) {
        this.id = id;
        this.name = name;
        this.message = message;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }
}
