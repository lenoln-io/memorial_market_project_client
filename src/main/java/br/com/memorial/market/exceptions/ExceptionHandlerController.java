package br.com.memorial.market.exceptions;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class ExceptionHandlerController {

    private final MessageSource messageSource;

    public ExceptionHandlerController(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ErrorMessageDTO>> handleBusinessException(
            MethodArgumentNotValidException ex
    ) {
        List<ErrorMessageDTO> errorMessageDTOList = new ArrayList<>();

        ex.getBindingResult().getFieldErrors().forEach(fieldError -> {
            String message = messageSource
                    .getMessage(fieldError, LocaleContextHolder.getLocale());

            //String messageError = String.format("Campo: %s - Erro: %s", fieldError.getField(), message);

            var messageError = new ErrorMessageDTO(fieldError.getField(), message);
            errorMessageDTOList.add(messageError);
        });

        return new ResponseEntity<>(errorMessageDTOList, HttpStatus.BAD_REQUEST);
    }
}
