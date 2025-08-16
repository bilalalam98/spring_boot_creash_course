package com.trmab.spring_boot_creash_course.database.repository

import com.trmab.spring_boot_creash_course.database.model.Note
import org.bson.types.ObjectId
import org.springframework.data.mongodb.repository.MongoRepository

interface NoteRepository: MongoRepository<Note, ObjectId> {
    fun findByOwnerId (ownerId: ObjectId): List<Note>
}