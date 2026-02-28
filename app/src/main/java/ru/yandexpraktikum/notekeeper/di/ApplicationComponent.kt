package ru.yandexpraktikum.notekeeper.di

import android.content.Context
import dagger.BindsInstance
import dagger.Component
import jakarta.inject.Singleton
import ru.yandexpraktikum.add_note.di.AddNoteSubcomponent
import ru.yandexpraktikum.all_notes.di.AllNotesSubcomponent
import ru.yandexpraktikum.core.di.CoreModule

@Singleton
@Component(
    modules = [CoreModule::class]
)
interface ApplicationComponent {

    fun addNoteSubcomponent(): AddNoteSubcomponent.Factory
    fun allNotesSubcomponent(): AllNotesSubcomponent.Factory

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance context: Context): ApplicationComponent
    }
}