package uz.said.lmsproservice.common.serializer;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static uz.said.lmsproservice.common.constants.AppConstants.DATE_TIME_FORMAT;


public class CustomDateTimeDeserializer extends JsonDeserializer<LocalDateTime> {
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_TIME_FORMAT);

    @Override
    public LocalDateTime deserialize(JsonParser jsonParser,
                                     DeserializationContext context) throws IOException {
        var dateTimeStr = jsonParser.getValueAsString();
        if (StringUtils.hasText(dateTimeStr)) {
            return LocalDateTime.parse(dateTimeStr, formatter);
        }
        return null;
    }
}
