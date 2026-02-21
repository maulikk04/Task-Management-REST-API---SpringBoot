package com.taskmanager.taskmanager.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.Instant;

@Document
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Project {

    @Id
    @Field(targetType = org.springframework.data.mongodb.core.mapping.FieldType.OBJECT_ID)
    private String id;
    private String name;
    private String description;

    private String owner;

    @CreatedDate
    private Instant createdAt;
}
