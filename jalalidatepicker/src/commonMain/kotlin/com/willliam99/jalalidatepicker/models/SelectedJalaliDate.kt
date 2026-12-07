package com.willliam99.jalalidatepicker.models

import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import kotlinx.serialization.Serializable

/**
 * Represents a selected date in the Jalali (Shamsi) calendar.
 *
 * This data class encapsulates the year, month, and day components of a date
 * according to the Jalali calendar system, also known as the Persian or Shamsi calendar.
 *
 * It is designed to be easily serialized and
 * passed between different components of an Android application.
 *
 * @property year The year component of the selected date in the Jalali calendar.
 * @property month The month component of the selected date in the Jalali calendar.
 *   The month is represented as an integer, typically ranging from 1 to 12.
 * @property day The day component of the selected date in the Jalali calendar.
 *   The day is represented as an integer, typically ranging from 1 to 31.
 *
 * @see Serializable
 */
@Serializable
data class SelectedJalaliDate(
    val year: Int,
    val month: Int,
    val day: Int
) {
    companion object {
        /** Use with `rememberSaveable(stateSaver = SelectedJalaliDate.Saver)`. */
        val Saver: Saver<SelectedJalaliDate, Any> = listSaver(
            save = {
                listOf(
                    it.year,
                    it.month,
                    it.day
                )
            },
            restore = {
                SelectedJalaliDate(
                    year = it[0],
                    month = it[1],
                    day = it[2]
                )
            }
        )
    }
}