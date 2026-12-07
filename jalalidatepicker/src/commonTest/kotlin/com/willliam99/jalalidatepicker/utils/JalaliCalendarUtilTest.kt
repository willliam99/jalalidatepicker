package com.willliam99.jalalidatepicker.utils

import kotlin.test.Test
import kotlin.test.assertEquals

class JalaliCalendarUtilTest {
    @Test
    fun nowruz1404() {
        JalaliCalendarUtil.convertGregorianToJalali(
            gregYear = 2025,
            gregMonth = 3,
            gregDay = 21
        )

        assertEquals(
            listOf(
                1404,
                1,
                1
            ),
            listOf(
                JalaliCalendarUtil.year,
                JalaliCalendarUtil.month,
                JalaliCalendarUtil.day
            )
        )
    }
}