package com.yuriisydorenko.parking.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.Duration;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class DurationFormatter {

    private static final String HMS_FORMAT = "%02d:%02d:%02d";

    public static String formatToHMS(Duration duration) {
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        long seconds = duration.getSeconds() % 60;
        return String.format(HMS_FORMAT, hours, minutes, seconds);
    }

}
