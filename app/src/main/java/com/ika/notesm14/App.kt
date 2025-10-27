package com.ika.notesm14

import android.app.Application
import androidx.room.Room
import com.ika.notesm14.data.local.AppDatabase

class App : Application() {
    companion object {
        lateinit var db: AppDatabase
    }

    override fun onCreate() {
        super.onCreate()
        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "notes_data"
        ).allowMainThreadQueries().build()
    }
}