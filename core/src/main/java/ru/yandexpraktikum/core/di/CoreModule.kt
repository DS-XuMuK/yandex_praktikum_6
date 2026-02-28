package ru.yandexpraktikum.core.di

import android.content.Context
import androidx.room.Room
import dagger.Binds
import dagger.Module
import dagger.Provides
import jakarta.inject.Singleton
import ru.yandexpraktikum.core.data.db.NoteDao
import ru.yandexpraktikum.core.data.db.NoteDatabase
import ru.yandexpraktikum.core.data.repository.NotesRepositoryImpl
import ru.yandexpraktikum.core.domain.repository.NotesRepository

private const val DATABASE_NAME = "note_database"

@Module
interface CoreModule {

    @Binds
    @Singleton
    fun bindNotesRepository(impl: NotesRepositoryImpl): NotesRepository

    companion object {
        @Provides
        @Singleton
        fun provideNoteDatabase(context: Context): NoteDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                NoteDatabase::class.java,
                DATABASE_NAME
            ).build()

        @Provides
        @Singleton
        fun provideNoteDao(noteDatabase: NoteDatabase): NoteDao =
            noteDatabase.noteDao()
    }
}