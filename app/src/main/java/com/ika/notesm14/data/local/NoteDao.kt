package com.ika.notesm14.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import com.ika.notesm14.data.models.NotesModel

@Dao
interface NoteDao {

    @Query("SELECT * FROM notes_list ORDER BY id DESC")
    fun getNotes(): List<NotesModel>

    @Upsert
    fun addNote(notesModel: NotesModel)

    @Delete
    fun deleteNote(notesModel: NotesModel)
}