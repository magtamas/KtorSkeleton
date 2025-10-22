package com.magware.weday.util.date

interface DateUtils {
    fun getCurrentTime(): String
    fun addHourToTime(time: String, hour: Int): String
    fun getEpochMillis(utcTimeStamp: String): Long
    fun isExpired(utcTimeStamp: String): Boolean
}