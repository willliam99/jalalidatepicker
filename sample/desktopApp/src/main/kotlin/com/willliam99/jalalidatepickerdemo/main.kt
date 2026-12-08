package com.willliam99.jalalidatepickerdemo

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        alwaysOnTop = true,
        title = "Jalali Date Picker (Demo)"
    ) {
        App()
    }
}