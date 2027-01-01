package ru.realism.cmp

import platform.UIKit.UIScreen

actual fun platformName(): String {
    val version = UIScreen.mainScreen.currentDevice.systemVersion
    return "iOS $version"
}
