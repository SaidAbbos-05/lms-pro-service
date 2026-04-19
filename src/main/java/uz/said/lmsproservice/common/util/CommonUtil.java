package uz.said.lmsproservice.common.util;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import org.antlr.v4.runtime.misc.NotNull;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.util.StringUtils;
import uz.said.lmsproservice.common.constants.HeaderConstants;
import uz.said.lmsproservice.exception.CustomException;
import uz.said.lmsproservice.security.CustomUserDetails;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

import static java.util.Objects.isNull;
import static uz.said.lmsproservice.common.constants.HeaderConstants.BEARER;

@Slf4j
@UtilityClass
public class CommonUtil {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    private static final Integer MIN_10_DIGIT_NUMBER = 1000000000;
    private static final String[] MONTHS = {
            "yanvar", "fevral", "mart", "aprel", "may", "iyun", "iyul", "avgust", "sentabr", "oktabr", "noyabr", "dekabr"
    };

    public static Integer get10DigitGlobalId(final Long id) {
        return Math.toIntExact(MIN_10_DIGIT_NUMBER + id);
    }

    public static <T> void executeAfterTxCommitAsync(Consumer<T> func, T parameter, Executor executorPool) {
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                CompletableFuture.runAsync(() -> func.accept(parameter), executorPool)
                        .exceptionally(ex -> {
                            log.error("Async post-commit task failed: {}", ex.getMessage(), ex);
                            return null;
                        });
            }
        });
    }

    public static <T> void executeAfterTxCommitSync(Consumer<T> func, T parameter) {
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                func.accept(parameter);
            }
        });
    }

    public static EvaluationContext getEvaluationContext(JoinPoint joinPoint) {
        EvaluationContext context = new StandardEvaluationContext();
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        String[] parameterNames = methodSignature.getParameterNames();
        Object[] args = joinPoint.getArgs();
        for (int i = 0; i < args.length; i++) {
            context.setVariable(parameterNames[i], args[i]);
        }
        return context;
    }

    public static boolean containsCyrillic(String input) {
        return input != null && input.codePoints()
                .allMatch(cp -> Character.UnicodeScript.of(cp) == Character.UnicodeScript.CYRILLIC);
    }

    public static <T> boolean isEmptyCollection(Collection<T> collection) {
        return collection == null || collection.isEmpty();
    }

    public static <T> Optional<T> checkForMapping(String json, Class<T> classType) {
        try {
            return Optional.of(OBJECT_MAPPER.readValue(json, classType));
        } catch (Exception ex) {
            return Optional.empty();
        }
    }

    public static <T> T checkForMappingOrThrow(String json, Class<T> classType) {
        try {
            return OBJECT_MAPPER.readValue(json, classType);
        } catch (Exception ex) {
            throw new CustomException("convert.to.object.failed");
        }
    }

    public static String toJson(Object object) {
        try {
            return OBJECT_MAPPER.writeValueAsString(object);
        } catch (Exception ex) {
            return null;
        }
    }

    public static String getFilenameByMinioUrl(final String minioUrl) {
        String[] urlComponents = minioUrl.split("/");
        return urlComponents[urlComponents.length - 1];
    }

    public static String removeHtmlTags(String htmlString) {
        return htmlString.replaceAll("<[^>]*>", "");
    }

    @NotNull
    public static CustomUserDetails getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (isNull(authentication) || isAnonymous(authentication)) ? null : (CustomUserDetails) authentication.getPrincipal();
    }

    public static String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader(HeaderConstants.AUTHORIZATION);
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith(BEARER)) {
            return bearerToken.substring(7);
        }
        return null;
    }

    public static String generateIdentifier() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }

    private static boolean isAnonymous(Authentication authentication) {
        return authentication.getPrincipal().equals("anonymousUser");
    }

    public static String getStacktrace(final Throwable error) {
        final StringWriter writer = new StringWriter();
        final PrintWriter printWriter = new PrintWriter(writer, true);
        error.printStackTrace(printWriter);
        return writer.getBuffer().toString();
    }

    public static String getDateString(LocalDate date) {
        if (date == null) {
            return "";
        }
        int year = date.getYear();
        String month = MONTHS[date.getMonthValue() - 1];
        int day = date.getDayOfMonth();
        return String.format("%s-yil %s-%s", year, day, month);
    }

    public static String getFormalShortname(String firstName, String lastName) {
        String first = firstName.substring(0, 2).toLowerCase();
        if (first.equals("sh") || first.equals("ch")) {
            first = firstName.charAt(0) + firstName.substring(1, 2).toLowerCase();
        } else {
            first = firstName.substring(0, 1);
        }
        String last = lastName.charAt(0) + lastName.substring(1).toLowerCase();
        return String.format("%s.%s", first, last);
    }

    public static String formatFullName(String firstName, String lastName, String middleName) {
        return lastName + "." + getInitial(firstName) + "." + getInitial(middleName);
    }

    private String getInitial(String name) {
        if (name == null || name.isEmpty()) return "";

        String lower = name.toLowerCase();

        if (lower.startsWith("sh")) return "Sh";
        if (lower.startsWith("ch")) return "Ch";

        return name.substring(0, 1).toUpperCase();
    }

}