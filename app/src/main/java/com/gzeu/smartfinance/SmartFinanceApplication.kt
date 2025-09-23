package com.gzeu.smartfinance

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * SmartFinance Application Class
 * Entry point pentru aplicația Android cu Hilt Dependency Injection
 */
@HiltAndroidApp
class SmartFinanceApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        // Inițializări globale aici
    }
}