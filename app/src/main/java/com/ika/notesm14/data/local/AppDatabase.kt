package com.ika.notesm14.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ika.notesm14.data.models.NotesModel

@Database(entities = [NotesModel::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): NoteDao
}