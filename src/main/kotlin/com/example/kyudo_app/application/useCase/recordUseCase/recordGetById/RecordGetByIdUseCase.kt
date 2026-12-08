package com.example.kyudo_app.application.useCase.recordUseCase.recordGetById

import com.example.kyudo_app.application.useCase.recordUseCase.recordGetByUser.RecordGetByUserDto

interface RecordGetByIdUseCase {
    fun getRecordById(recordId: String, userId: String): RecordGetByUserDto?
}
