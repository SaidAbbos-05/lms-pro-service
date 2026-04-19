package uz.said.lmsproservice.common.constants;

public interface AppConstants {
    String API_VERSION = "/api/v1";
    String DOCUMENT_CODE_PREFIX = "OS";
    String INTERNAL = "internal";
    Long DEFAULT_IDENTIFIER = 0L;
    String DATE_TIME_FORMAT = "dd.MM.yyyy HH:mm:ss";
    String DATE_FORMAT = "dd.MM.yyyy";
    int batch_page_size = 300;
    String DEFAULT_PHONE_NUMBER = "+998 (71) 207-73-77";
    String EDMS_MONITORING_CHAT_ID = "-4123713753";
    String[] WHITE_LIST = {"/api/v1/auth/**", "/swagger-ui/**", "/v3/api-docs/**"};
}
