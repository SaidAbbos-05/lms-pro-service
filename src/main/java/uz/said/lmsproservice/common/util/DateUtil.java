package uz.said.lmsproservice.common.util;

// import uz.phoenix.courtedms.task.constant.TaskExecutionIntervalType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DateUtil {

    public static LocalDateTime getUtc(final LocalDateTime dateTime) {
        return dateTime.atZone(ZoneId.systemDefault()).withZoneSameInstant(ZoneId.of("UTC")).toLocalDateTime();
    }

    public static LocalDateTime getUtc(final LocalDate date) {
        return date.atStartOfDay().atZone(ZoneId.systemDefault()).withZoneSameInstant(ZoneId.of("UTC")).toLocalDateTime();
    }

    public static String getTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        return now.format(format);
    }

    public static String formatDate(LocalDate date) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return format.format(date);
    }

    public static String formatDateTime(LocalDateTime dateTime) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        return dateTime.format(format);
    }

    public static String formatDate(LocalDateTime dateTime) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return dateTime.format(format);
    }

    public static String getCurrentYearSuffix() {
        return String.valueOf(LocalDate.now().getYear()).substring(2);
    }

    // Commented out due to missing TaskExecutionIntervalType
    /*
    public static List<LocalDate> getExecutionDates(LocalDate startDate, LocalDate endDate, TaskExecutionIntervalType intervalType) {
        List<LocalDate> result = new ArrayList<>();
        while (startDate.isBefore(endDate)) {
            result.add(startDate);
            startDate = getNextExecutionDate(startDate, intervalType);
        }
        return result;
    }

    public static LocalDate getNextExecutionDate(LocalDate current, TaskExecutionIntervalType intervalType) {
        return switch (intervalType) {
            case DAILY -> current.plusDays(1);
            case WEEKLY -> current.plusWeeks(1);
            case MONTHLY -> current.plusMonths(1);
            case QUARTERLY -> current.plusMonths(3);
            case YEARLY -> current.plusYears(1);
            case CUSTOM -> throw new IllegalArgumentException("Custom interval type is not supported");
        };
    }
    */
}
