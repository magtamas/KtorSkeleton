package com.magware.weday.util.date

import kotlinx.datetime.Clock
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.plus

class DateUtilsImpl : DateUtils {

    override fun getCurrentTime(): String =
        Clock.System.now().toString()

    override fun addHourToTime(time: String, hour: Int): String {
        return Instant.parse(
            input = time
        ).plus(
            value = hour,
            unit = DateTimeUnit.HOUR,
            timeZone = TimeZone.UTC
        ).toString()
    }
}