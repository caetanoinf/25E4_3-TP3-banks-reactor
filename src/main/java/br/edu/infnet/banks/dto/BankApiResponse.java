package br.edu.infnet.banks.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankApiResponse {
    private String ispb;
    private String name;
    private Integer code;
    private String fullName;
}
