package com.tuempresa.franchise.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "branches")
public class Branch {
    @Id
    private String id;
    private String name;

    @Indexed
    private String franchiseId;
}
