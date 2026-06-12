package bkrest.com.example.ticketapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice // Poore project ka Global Error Catcher
public class GlobalExceptionHandler {

    // Yeh method tab chalega jab @Valid fail hoga
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        // Spring Boot ne jo lamba error pheka tha, hum usme se sirf kaam ki cheez nikal rahe hain
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField(); // Kis field mein galti hai (jaise "price")
            String errorMessage = error.getDefaultMessage(); // Kya galti hai (jo message humne Entity mein likha tha)
            errors.put(fieldName, errorMessage);
        });

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }




    //-------------------------------------------------------------------
    // Yeh method tab chalega jab hum manual RuntimeException throw karenge
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeExceptions(RuntimeException ex) {

        Map<String, String> error = new HashMap<>();
        // Exception ke andar jo message humne likha tha (jaise "Yeh event exist nahi karta!"), usko nikal rahe hain
        error.put("error", ex.getMessage());

        // HttpStatus.NOT_FOUND ka matlab hai 404 (Data nahi mila)
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}


