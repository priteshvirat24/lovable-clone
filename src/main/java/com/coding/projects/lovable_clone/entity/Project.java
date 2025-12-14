package com.coding.projects.lovable_clone.entity;


import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Project {


    Long id;

    String name;

    User owner;

    Boolean isPublic = false;




}
