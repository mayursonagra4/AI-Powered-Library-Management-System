package com.mayur.ai.dto;

import com.mayur.ai.domain.AiChatMessageRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AiChatMessageDTO {

    private Long id;
    private AiChatMessageRole role;
    private String content;
    private LocalDateTime createdAt;
}


