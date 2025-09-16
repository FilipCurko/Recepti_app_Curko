package com.curko.receptiapp

import android.app.Application
import com.curko.receptiapp.curko.data.local.AppDatabase
import com.curko.receptiapp.curko.data.repository.ReceptRepository

class ReceptiApplication : Application() {
    // Using by lazy so the database and repository are only created when needed
    // rather than when the application starts
    private val database by lazy { AppDatabase.getDatabase(this) }
    val receptRepository by lazy { ReceptRepository(database.receptDao()) }
}