package com.coding.projects.lovable_clone.entity;


import com.coding.projects.lovable_clone.enums.MessageRole;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)

public class ChatMessages {

    Long id;

    ChatSession chatSession;

    String content;
    MessageRole role;


    String toolCalls;

    Integer tokenUsed;

    Instant createdAt;

}
