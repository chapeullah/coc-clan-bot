package com.chapeullah.cocclanbot.telegram.notification;

import com.chapeullah.cocclanbot.war.model.War;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TelegramWarNotificationServiceTest {

    private final TelegramWarNotificationService service =
            new TelegramWarNotificationService(null, null, null, null, null, null);

    @ParameterizedTest
    @CsvSource({
            "preparation, 1, 25, PREPARATION",
            "inWar, -1, 23, FIRST_ATTACK",
            "inWar, -13, 11, FIRST_ATTACK",
            "inWar, -25, -1,",
            "warEnded, -23, 1,"
    })
    void resolvesOnlyPreparationAndStartNotifications(
            String state, long hoursUntilStart, long hoursUntilEnd, TelegramWarNotificationType expectedType) {
        Instant now = Instant.now();
        War war = mock(War.class);
        when(war.getState()).thenReturn(state);
        when(war.getStartTime()).thenReturn(now.plus(hoursUntilStart, ChronoUnit.HOURS));
        when(war.getEndTime()).thenReturn(now.plus(hoursUntilEnd, ChronoUnit.HOURS));

        assertThat(service.resolveNotificationType(war)).isEqualTo(Optional.ofNullable(expectedType));
    }
}
