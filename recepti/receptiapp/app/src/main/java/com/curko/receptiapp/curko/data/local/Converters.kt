package com.curko.receptiapp.curko.data.local

import androidx.room.TypeConverter
import com.curko.receptiapp.curko.data.model.Kuhinja
import java.util.Date

class Converters {
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }

    @TypeConverter
    fun fromKuhinja(value: String?): Kuhinja? {
        return value?.let { Kuhinja.valueOf(it) }
    }

    @TypeConverter
    fun kuhinjaToString(kuhinja: Kuhinja?): String? {
        return kuhinja?.name
    }
}