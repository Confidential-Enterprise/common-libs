package com.commons.event;

import lombok.Data;

@Data
public class BaseEvent {
    private String eventType;
    private String payload;
}
