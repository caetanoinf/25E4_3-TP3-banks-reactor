package br.edu.infnet.banks.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("banks")
public class Bank {

    @Id
    private Long id;

    private String ispb;
    private String name;
    private Integer code;
    private String fullName;
}
