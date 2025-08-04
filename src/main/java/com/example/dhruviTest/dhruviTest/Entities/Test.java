package com.example.dhruviTest.dhruviTest.Entities;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name ="Test")
@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class Test {

    @Id
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(strategy = "system-uuid", name = "uuid")
    private String testId;

    @Column
    private String testName;


}
