package com.trmab.spring_boot_creash_course.database.model

import jakarta.validation.constraints.Email
import org.bson.types.ObjectId
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("users")
data class User(
    @Id val id: ObjectId = ObjectId(),
    val email: String,
    val hashedPassword: String,
)
