package dev.project.api_rest.domain.dto;

import lombok.Data;

@Data
public class AccountDTO {
    private String number;
    private String agency;
    private float balance;
    private float limit;
}
