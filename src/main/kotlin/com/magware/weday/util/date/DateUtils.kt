package com.magware.weday.util.date

interface DateUtils {
    sealed interface DateType {
        object Second : DateType
        object Minute : DateType
        object Hour : DateType
        object Day : DateType
        object Week : DateType
        object Month : DateType
        object Year : DateType
    }

    fun getCurrentTime(): String
    fun addHourToTime(time: String, hour: Int): String
}