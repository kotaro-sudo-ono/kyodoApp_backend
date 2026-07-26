package com.example.kyudo_app.application.useCase.recordUseCase.recordGetByUser

interface RecordGetByUserUseCase {
    fun getRecordsByUserId(userId: String, months: List<String>? = null): List<RecordGetByUserDto>
}
