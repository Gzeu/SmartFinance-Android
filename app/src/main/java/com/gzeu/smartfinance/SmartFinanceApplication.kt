package com.gzeu.smartfinance

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * SmartFinance Application Class
 * Entry point for Android app with Hilt Dependency Injection
 */
@HiltAndroidApp
class SmartFinanceApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        // Global initializations here
    }
}