package br.com.memorial.market.exceptions;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorMessageDTO {
    //Data To Object
    private String field;
    private String message;

}
