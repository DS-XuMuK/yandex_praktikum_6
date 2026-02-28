package ru.yandexpraktikum.core.data.mappers

import jakarta.inject.Inject
import ru.yandexpraktikum.core.data.model.NoteEntity
import ru.yandexpraktikum.core.domain.model.Note

class DataNoteMapper @Inject constructor() {
    fun mapToDomain(note: NoteEntity): Note {
        return Note(
            id = note.id,
            title = note.title,
            content = note.content
        )
    }

    fun mapToEntity(note: Note): NoteEntity {
        return NoteEntity(
            id = note.id,
            title = note.title,
            content = note.content
        )
    }
}