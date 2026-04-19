package uz.said.lmsproservice.exception;


import org.springframework.http.ResponseEntity;

public class CustomException extends RuntimeException{

    private ResponseEntity<?> response;

    public CustomException(ResponseEntity<?> response) {
        super(response.getBody() != null ? response.getBody().toString() : "An error occurred");
           this.response = response;
    }

    public CustomException(String message) {
        super(message);
    }
}
