package com.example.kibasdkpoc

import android.app.Application
import android.util.Log
import com.example.kibasdkpoc.analytics.MyAnalyticsProvider
import com.greencopper.leapmobile.sdk.LeapMobileSDK
import com.greencopper.leapmobile.toolkit.logging.LogLevel
import com.greencopper.leapmobile.toolkit.logging.multilogging.LoggingConfiguration

class SDKDemoApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        LeapMobileSDK.initialize(
            this,
            BuildConfig.SDK_DEMO_API_KEY,
            logging = HostLoggingConfiguration(),
            metrics = MyAnalyticsProvider(),
        )
    }
}

private class HostLoggingConfiguration : LoggingConfiguration {
    override fun log(priority: LogLevel, message: String, tag: String?, throwable: Throwable?) {
        val t = tag ?: "LeapSDK"
        val msg = if (throwable != null) "$message\n${Log.getStackTraceString(throwable)}" else message
        Log.println(priority.value, t, msg)
    }
}
