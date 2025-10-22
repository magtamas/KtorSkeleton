package com.magware.weday.util.date

import kotlinx.datetime.Clock
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.isDistantPast
import kotlinx.datetime.plus

class DateUtilsImpl : DateUtils {

    private fun getNow(): Instant = Clock.System.now()

    override fun getCurrentTime(): String =
        getNow().toString()

    override fun addHourToTime(time: String, hour: Int): String {
        return Instant.parse(
            input = time
        ).plus(
            value = hour,
            unit = DateTimeUnit.HOUR,
            timeZone = TimeZone.UTC
        ).toString()
    }

    override fun getEpochMillis(utcTimeStamp: String) =
        Instant.parse(
            input = utcTimeStamp
        ).toEpochMilliseconds()

    override fun isExpired(utcTimeStamp: String): Boolean =
        Instant.parse(
            input = utcTimeStamp
        ) < getNow()
}